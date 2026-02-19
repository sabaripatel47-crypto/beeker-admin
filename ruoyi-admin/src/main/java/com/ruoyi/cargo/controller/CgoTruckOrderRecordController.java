package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.dto.RecordOperationRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoTruckOrderRecord;
import com.ruoyi.cargo.service.ICgoTruckOrderRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 集卡订单操作记录Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "集卡订单操作记录管理")
@RestController
@RequestMapping("/cargo/truckOrderRecord")
public class CgoTruckOrderRecordController extends BaseController
{
    @Autowired
    private ICgoTruckOrderRecordService cgoTruckOrderRecordService;

    /**
     * 查询集卡订单操作记录列表
     */
    @ApiOperation("查询集卡订单操作记录列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        try {
            startPage();
            List<CgoTruckOrderRecord> list = cgoTruckOrderRecordService.selectCgoTruckOrderRecordList(cgoTruckOrderRecord);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询集卡订单操作记录列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据订单ID查询操作记录列表
     */
    @ApiOperation("根据订单ID查询操作记录列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:list')")
    @GetMapping("/listByOrderId/{truckOrderId}")
    public AjaxResult listByOrderId(@PathVariable("truckOrderId") String truckOrderId)
    {
        try {
            List<CgoTruckOrderRecord> list = cgoTruckOrderRecordService.selectCgoTruckOrderRecordByOrderId(truckOrderId);
            return success(list);
        } catch (Exception e) {
            logger.error("根据订单ID查询操作记录列表失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出集卡订单操作记录列表
     */
    @ApiOperation("导出集卡订单操作记录列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:export')")
    @Log(title = "集卡订单操作记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        try {
            List<CgoTruckOrderRecord> list = cgoTruckOrderRecordService.selectCgoTruckOrderRecordList(cgoTruckOrderRecord);
            ExcelUtil<CgoTruckOrderRecord> util = new ExcelUtil<CgoTruckOrderRecord>(CgoTruckOrderRecord.class);
            util.exportExcel(response, list, "集卡订单操作记录数据");
        } catch (Exception e) {
            logger.error("导出集卡订单操作记录列表失败", e);
        }
    }

    /**
     * 获取集卡订单操作记录详细信息
     */
    @ApiOperation("查询集卡订单操作记录列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckOrderRecordService.selectCgoTruckOrderRecordById(id));
        } catch (Exception e) {
            logger.error("获取集卡订单操作记录详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增集卡订单操作记录
     */
    @ApiOperation("新增集卡订单操作记录")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:add')")
    @Log(title = "集卡订单操作记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        try {
            return toAjax(cgoTruckOrderRecordService.insertCgoTruckOrderRecord(cgoTruckOrderRecord));
        } catch (Exception e) {
            logger.error("新增集卡订单操作记录失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改集卡订单操作记录
     */
    @ApiOperation("修改集卡订单操作记录")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:edit')")
    @Log(title = "集卡订单操作记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        try {
            return toAjax(cgoTruckOrderRecordService.updateCgoTruckOrderRecord(cgoTruckOrderRecord));
        } catch (Exception e) {
            logger.error("修改集卡订单操作记录失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除集卡订单操作记录
     */
    @ApiOperation("删除集卡订单操作记录")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:remove')")
    @Log(title = "集卡订单操作记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckOrderRecordService.deleteCgoTruckOrderRecordByIds(ids));
        } catch (Exception e) {
            logger.error("删除集卡订单操作记录失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 记录订单操作
     */
    @ApiOperation("记录订单操作")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderRecord:add')")
    @Log(title = "记录订单操作", businessType = BusinessType.INSERT)
    @PostMapping("/recordOperation")
    public AjaxResult recordOperation(@RequestBody RecordOperationRequest request)
    {
        try {
            int result = cgoTruckOrderRecordService.recordOrderOperation(
                request.getTruckOrderId(),
                request.getOperatorId(),
                request.getOperatorType(),
                request.getOperateType(),
                request.getBeforeOperate(),
                request.getAfterOperate(),
                request.getOperatorRemark()
            );
            return toAjax(result);
        } catch (Exception e) {
            logger.error("记录订单操作失败", e);
            return error("记录操作失败，请联系管理员");
        }
    }

}