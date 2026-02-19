package com.ruoyi.cargo.service;

import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;
import com.qcloud.cos.exception.CosClientException;
import com.qcloud.cos.exception.CosServiceException;
import com.qcloud.cos.http.HttpProtocol;
import com.qcloud.cos.model.*;
import com.qcloud.cos.region.Region;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.InputStream;
import java.util.Date;
import java.util.UUID;

/**
 * 腾讯云COS服务工具类
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
@Service
public class CosService
{
    private static final Logger log = LoggerFactory.getLogger(CosService.class);

    @Value("${cos.secretId:}")
    private String secretId;

    @Value("${cos.secretKey:}")
    private String secretKey;

    @Value("${cos.region:}")
    private String region;

    @Value("${cos.bucketName:}")
    private String bucketName;

    @Value("${cos.domain:}")
    private String domain;

    /** 预签名URL有效期（秒），默认1小时 */
    @Value("${cos.presignedUrlExpiration:3600}")
    private long presignedUrlExpiration;

    private COSClient cosClient;

    /**
     * 初始化COS客户端
     */
    @PostConstruct
    public void init()
    {
        if (StringUtils.isEmpty(secretId) || StringUtils.isEmpty(secretKey) || StringUtils.isEmpty(region))
        {
            log.warn("腾讯云COS配置未完整，COS功能将不可用");
            return;
        }

        try
        {
            // 1 初始化用户身份信息（secretId, secretKey）
            COSCredentials cred = new BasicCOSCredentials(secretId, secretKey);
            // 2 设置bucket的地域, COS地域的简称请参照 https://www.qcloud.com/document/product/436/6224
            Region regionObj = new Region(region);
            ClientConfig clientConfig = new ClientConfig(regionObj);
            // 3 使用https协议
            clientConfig.setHttpProtocol(HttpProtocol.https);
            // 4 生成cos客户端
            cosClient = new COSClient(cred, clientConfig);
            log.info("腾讯云COS客户端初始化成功");
        }
        catch (Exception e)
        {
            log.error("腾讯云COS客户端初始化失败", e);
        }
    }

    /**
     * 上传文件到COS
     * 
     * @param file 文件
     * @param folder 文件夹路径（可选）
     * @return 文件在COS中的key
     */
    public String uploadFile(MultipartFile file, String folder)
    {
        if (cosClient == null)
        {
            throw new RuntimeException("COS客户端未初始化，请检查配置");
        }

        if (file == null || file.isEmpty())
        {
            throw new RuntimeException("上传文件不能为空");
        }

        try
        {
            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (StringUtils.isNotEmpty(originalFilename) && originalFilename.contains("."))
            {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String fileName = UUID.randomUUID().toString().replace("-", "") + fileExtension;

            // 构建文件key
            String key;
            if (StringUtils.isNotEmpty(folder))
            {
                // 确保folder以/开头，不以/结尾
                folder = folder.startsWith("/") ? folder : "/" + folder;
                folder = folder.endsWith("/") ? folder.substring(0, folder.length() - 1) : folder;
                key = folder + "/" + fileName;
            }
            else
            {
                key = fileName;
            }

            // 获取文件输入流
            InputStream inputStream = file.getInputStream();

            // 创建上传对象元数据
            ObjectMetadata objectMetadata = new ObjectMetadata();
            objectMetadata.setContentLength(file.getSize());
            objectMetadata.setContentType(file.getContentType());

            // 创建PutObjectRequest对象
            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, key, inputStream, objectMetadata);

            // 设置存储类型为私有
            putObjectRequest.setStorageClass(StorageClass.Standard);

            // 执行上传
            PutObjectResult putObjectResult = cosClient.putObject(putObjectRequest);
            log.info("文件上传成功，ETag: {}, Key: {}", putObjectResult.getETag(), key);

            return key;
        }
        catch (CosServiceException e)
        {
            log.error("COS服务异常：{}", e.getErrorMessage(), e);
            throw new RuntimeException("文件上传失败：" + e.getErrorMessage());
        }
        catch (CosClientException e)
        {
            log.error("COS客户端异常", e);
            throw new RuntimeException("文件上传失败：" + e.getMessage());
        }
        catch (Exception e)
        {
            log.error("文件上传异常", e);
            throw new RuntimeException("文件上传失败：" + e.getMessage());
        }
    }

    /**
     * 生成预签名URL
     * 
     * @param key 文件在COS中的key
     * @return 预签名URL
     */
    public String generatePresignedUrl(String key)
    {
        return generatePresignedUrl(key, presignedUrlExpiration);
    }

    /**
     * 生成预签名URL
     * 
     * @param key 文件在COS中的key
     * @param expiration 有效期（秒）
     * @return 预签名URL
     */
    public String generatePresignedUrl(String key, long expiration)
    {
        if (cosClient == null)
        {
            throw new RuntimeException("COS客户端未初始化，请检查配置");
        }

        if (StringUtils.isEmpty(key))
        {
            throw new RuntimeException("文件key不能为空");
        }

        try
        {
            GeneratePresignedUrlRequest req = new GeneratePresignedUrlRequest(bucketName, key);
            // 设置HTTP方法为GET
            req.setMethod(com.qcloud.cos.http.HttpMethodName.GET);
            // 设置过期时间
            Date expirationDate = new Date(System.currentTimeMillis() + expiration * 1000);
            req.setExpiration(expirationDate);

            // 生成预签名URL
            java.net.URL url = cosClient.generatePresignedUrl(req);
            return url.toString();
        }
        catch (CosServiceException e)
        {
            log.error("生成预签名URL失败：{}", e.getErrorMessage(), e);
            throw new RuntimeException("生成预签名URL失败：" + e.getErrorMessage());
        }
        catch (CosClientException e)
        {
            log.error("生成预签名URL失败", e);
            throw new RuntimeException("生成预签名URL失败：" + e.getMessage());
        }
    }

    /**
     * 删除文件
     * 
     * @param key 文件在COS中的key
     * @return 是否删除成功
     */
    public boolean deleteFile(String key)
    {
        if (cosClient == null)
        {
            throw new RuntimeException("COS客户端未初始化，请检查配置");
        }

        if (StringUtils.isEmpty(key))
        {
            throw new RuntimeException("文件key不能为空");
        }

        try
        {
            cosClient.deleteObject(bucketName, key);
            log.info("文件删除成功，Key: {}", key);
            return true;
        }
        catch (CosServiceException e)
        {
            log.error("删除文件失败：{}", e.getErrorMessage(), e);
            // 如果文件不存在，也认为删除成功
            if (e.getStatusCode() == 404)
            {
                return true;
            }
            throw new RuntimeException("删除文件失败：" + e.getErrorMessage());
        }
        catch (CosClientException e)
        {
            log.error("删除文件失败", e);
            throw new RuntimeException("删除文件失败：" + e.getMessage());
        }
    }

    /**
     * 检查文件是否存在
     * 
     * @param key 文件在COS中的key
     * @return 是否存在
     */
    public boolean doesObjectExist(String key)
    {
        if (cosClient == null)
        {
            return false;
        }

        if (StringUtils.isEmpty(key))
        {
            return false;
        }

        try
        {
            return cosClient.doesObjectExist(bucketName, key);
        }
        catch (Exception e)
        {
            log.error("检查文件是否存在失败", e);
            return false;
        }
    }

    /**
     * 获取文件访问URL（如果配置了自定义域名）
     * 
     * @param key 文件在COS中的key
     * @return 文件访问URL
     */
    public String getFileUrl(String key)
    {
        if (StringUtils.isNotEmpty(domain))
        {
            // 使用自定义域名
            String domainUrl = domain.endsWith("/") ? domain.substring(0, domain.length() - 1) : domain;
            String keyPath = key.startsWith("/") ? key : "/" + key;
            return domainUrl + keyPath;
        }
        else
        {
            // 使用默认域名
            return "https://" + bucketName + ".cos." + region + ".myqcloud.com/" + key;
        }
    }

    /**
     * 关闭COS客户端
     */
    public void shutdown()
    {
        if (cosClient != null)
        {
            cosClient.shutdown();
            log.info("COS客户端已关闭");
        }
    }
}

