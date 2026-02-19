package com.ruoyi.cargo.controller;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoBulkOrderInfo;
import com.ruoyi.cargo.domain.CgoBulkExtraFeeType;
import com.ruoyi.cargo.domain.dto.*;
import com.ruoyi.cargo.service.ICgoBulkOrderInfoService;
import com.ruoyi.cargo.service.ICgoBulkExtraFeeTypeService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 散货订单信息Controller
 *
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货订单管理")
@RestController
@RequestMapping("/cargo/bulkOrder")
public class CgoBulkOrderController extends BaseController
{
    @Autowired
    private ICgoBulkOrderInfoService cgoBulkOrderInfoService;

    @Autowired
    private ICgoBulkExtraFeeTypeService cgoBulkExtraFeeTypeService;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    /**
     * 查询散货订单信息列表
     */
    @ApiOperation("查询散货订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        try {
            // 不在Controller中调用startPage()，由Service方法内部调用，确保分页信息正确
            startPage();
            List<CgoBulkOrderInfo> list = cgoBulkOrderInfoService.selectCgoBulkOrderInfoListWithExtraFees(cgoBulkOrderInfo);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货订单信息列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货订单信息列表
     */
    @ApiOperation("导出散货订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:export')")
    @Log(title = "散货订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        try {
            List<CgoBulkOrderInfo> list = cgoBulkOrderInfoService.selectCgoBulkOrderInfoList(cgoBulkOrderInfo);
            ExcelUtil<CgoBulkOrderInfo> util = new ExcelUtil<CgoBulkOrderInfo>(CgoBulkOrderInfo.class);
            util.exportExcel(response, list, "散货订单信息数据");
        } catch (Exception e) {
            logger.error("导出散货订单信息列表时发生错误: ", e);
        }
    }

    /**
     * 获取散货订单信息详细信息
     */
    @ApiOperation("获取散货订单信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkOrderInfoService.selectCgoBulkOrderInfoById(id));
        } catch (Exception e) {
            logger.error("获取散货订单信息详细信息时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 根据订单号获取散货订单信息详细信息
     */
    @ApiOperation("根据订单号获取散货订单信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:query')")
    @GetMapping(value = "/order/{bulkOrderId}")
    public AjaxResult getInfoByOrderId(@PathVariable("bulkOrderId") String bulkOrderId)
    {
        try {
            return success(cgoBulkOrderInfoService.selectCgoBulkOrderInfoByOrderId(bulkOrderId));
        } catch (Exception e) {
            logger.error("根据订单号获取散货订单信息详细信息时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货订单信息
     */
    @ApiOperation("新增散货订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:add')")
    @Log(title = "散货订单信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        try {
            return toAjax(cgoBulkOrderInfoService.insertCgoBulkOrderInfo(cgoBulkOrderInfo));
        } catch (Exception e) {
            logger.error("新增散货订单信息时发生错误: ", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改散货订单信息
     */
    @ApiOperation("修改散货订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:edit')")
    @Log(title = "散货订单信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        try {
            return toAjax(cgoBulkOrderInfoService.updateCgoBulkOrderInfo(cgoBulkOrderInfo));
        } catch (Exception e) {
            logger.error("修改散货订单信息时发生错误: ", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除散货订单信息
     */
    @ApiOperation("删除散货订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:remove')")
    @Log(title = "散货订单信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkOrderInfoService.deleteCgoBulkOrderInfoByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货订单信息时发生错误: ", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 散货询价下单
     */
    @ApiOperation("散货询价下单")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:quotation')")
    @Log(title = "散货询价下单", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult createOrder(@RequestBody BulkQuotationRequest request)
    {
        try {
            BulkQuotationResponse response = cgoBulkOrderInfoService.processBulkQuotation(request);
            if (response.getSuccess()) {
                return success(response);
            } else {
                return error(response.getMessage());
            }
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("散货询价下单时发生错误: ", e);
            return error("散货下单失败，请联系管理员");
        }
    }

    /**
     * 计算散货价格
     */
    @ApiOperation("计算散货价格")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:calculate')")
    @PostMapping("/calculate")
    public AjaxResult calculatePrice(@RequestBody BulkQuotationRequest request)
    {
        try {
            BulkQuotationResponse response = cgoBulkOrderInfoService.calculateBulkPrice(request);
            if (response.getSuccess()) {
                return success(response);
            } else {
                return error(response.getMessage());
            }
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("计算散货价格时发生错误: ", e);
            return error("询价失败，请联系管理员");
        }
    }

    /**
     * 更新订单状态
     */
    @ApiOperation("更新订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:edit')")
    @Log(title = "散货订单状态更新", businessType = BusinessType.UPDATE)
    @PutMapping("/status")
    public AjaxResult updateOrderStatus(@RequestBody Map<String, String> params)
    {
        try {
            String bulkOrderId = params.get("bulkOrderId");
            String status = params.get("status");
            String statusInfo = params.get("statusInfo");

            if (bulkOrderId == null || status == null) {
                return error("订单号和状态不能为空");
            }

            int result = cgoBulkOrderInfoService.updateOrderStatus(bulkOrderId, status, statusInfo);
            if (result == -1) {
                return error("状态流转不允许，当前状态不能流转到目标状态");
            } else if (result > 0) {
                return success("订单状态更新成功");
            } else if (result == -2) {
                return error("当前询价记录已过期，请重新询价下单");
            } else {
                return error("订单状态更新失败");
            }
        } catch (Exception e) {
            logger.error("更新订单状态时发生错误: ", e);
            return error("订单状态更新失败，请联系管理员");
        }
    }

    /**
     * 根据客户ID查询订单列表
     */
    @ApiOperation("根据客户ID查询订单列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:list')")
    @GetMapping("/customer/{customerId}")
    public TableDataInfo getOrdersByCustomerId(@PathVariable("customerId") Long customerId)
    {
        try {
            startPage();
            List<CgoBulkOrderInfo> list = cgoBulkOrderInfoService.selectCgoBulkOrderInfoByCustomerId(customerId);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("根据客户ID查询订单列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据客户ID和订单状态查询订单列表
     */
    @ApiOperation("根据客户ID和订单状态查询订单列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:list')")
    @GetMapping("/customer/{customerId}/status/{orderStatus}")
    public TableDataInfo getOrdersByCustomerIdAndStatus(@PathVariable("customerId") Long customerId,
                                                        @PathVariable("orderStatus") String orderStatus)
    {
        try {
            startPage();
            List<CgoBulkOrderInfo> list = cgoBulkOrderInfoService.selectCgoBulkOrderInfoByCustomerIdAndStatus(customerId, orderStatus);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("根据客户ID和订单状态查询订单列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 取消订单
     */
    @ApiOperation("取消订单")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:cancel')")
    @Log(title = "取消散货订单", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel")
    public AjaxResult cancelOrder(@RequestBody CancelBulkOrderRequest request)
    {
        try {
            int result = cgoBulkOrderInfoService.cancelOrder(
                request.getBulkOrderId(),
                request.getReason()
            );

            if (result == -1) {
                return error("当前订单状态不允许取消");
            } else if (result == 0) {
                return error("取消订单失败");
            } else if(result == 1){
                return success("取消订单申请已发送");
            } else{
                return success("取消订单成功");
            }
        } catch (Exception e) {
            logger.error("取消订单时发生错误: ", e);
            return error("取消订单失败，请联系管理员");
        }
    }

    /**
     * 审核取消订单
     */
    @ApiOperation("审核取消订单")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:review')")
    @Log(title = "审核取消散货订单", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewCancel")
    public AjaxResult reviewCancelOrder(@RequestBody ReviewCancelBulkOrderRequest request)
    {
        try {
            int result = cgoBulkOrderInfoService.reviewCancelOrder(
                request.getBulkOrderId(),
                request.isApproved(),
                request.getReason()
            );

            if (result == -1) {
                return error("该订单取消申请已审核");
            } else if (result == -2) {
                return error("权限不足，只有管理员可以审核");
            } else if (result == 0) {
                return error("审核失败");
            } else {
                return success("审核成功");
            }
        } catch (Exception e) {
            logger.error("审核取消订单时发生错误: ", e);
            return error("审核失败，请联系管理员");
        }
    }

    /**
     * 获取额外费用类型列表
     */
    @ApiOperation("获取额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:query')")
    @GetMapping("/extraFeeTypes")
    public AjaxResult getExtraFeeTypes()
    {
        try {
            List<CgoBulkExtraFeeType> extraFeeTypes = cgoBulkExtraFeeTypeService.selectCgoBulkExtraFeeTypeList(new CgoBulkExtraFeeType());
            return success(extraFeeTypes);
        } catch (Exception e) {
            logger.error("获取额外费用类型列表时发生错误: ", e);
            return error("获取额外费用类型失败，请联系管理员");
        }
    }

    /**
     * 添加额外费用
     */
    @ApiOperation("添加额外费用")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:edit')")
    @Log(title = "添加额外费用", businessType = BusinessType.UPDATE)
    @PostMapping("/addExtraFee")
    public AjaxResult addExtraFee(@RequestBody AddBulkExtraFeeRequest request)
    {
        try {
            int result = cgoBulkOrderInfoService.addExtraFee(
                request.getBulkOrderId(),
                request.getFeeType(),
                request.getFeeAmount(),
                request.getFeeRemark()
            );
            return toAjax(result);
        } catch (Exception e) {
            logger.error("添加额外费用时发生错误: ", e);
            return error("添加额外费用失败，请联系管理员");
        }
    }

    /**
     * 获取订单额外费用列表
     */
    @ApiOperation("获取订单额外费用列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:query')")
    @GetMapping("/extraFees/{bulkOrderId}")
    public AjaxResult getExtraFees(@PathVariable("bulkOrderId") String bulkOrderId)
    {
        try {
            List<Map<String, Object>> extraFees = cgoBulkOrderInfoService.getOrderExtraFees(bulkOrderId);
            return success(extraFees);
        } catch (Exception e) {
            logger.error("获取订单额外费用列表时发生错误: ", e);
            return error("获取订单额外费用失败，请联系管理员");
        }
    }

    /**
     * 删除额外费用
     */
    @ApiOperation("删除额外费用")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:edit')")
    @Log(title = "删除额外费用", businessType = BusinessType.DELETE)
    @DeleteMapping("/deleteExtraFee")
    public AjaxResult deleteExtraFee(@RequestBody AddBulkExtraFeeRequest request)
    {
        try {
            int result = cgoBulkOrderInfoService.deleteExtraFee(
                request.getBulkOrderId(),
                request.getFeeType(),
                request.getFeeAmount(),
                request.getFeeRemark()
            );
            return toAjax(result);
        } catch (Exception e) {
            logger.error("删除额外费用时发生错误: ", e);
            return error("删除额外费用失败，请联系管理员");
        }
    }

    /**
     * 更新订单备注
     */
    @ApiOperation("更新订单备注")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:edit')")
    @Log(title = "更新订单备注", businessType = BusinessType.UPDATE)
    @PutMapping("/remark")
    public AjaxResult updateOrderRemark(@RequestBody UpdateBulkOrderRemarkRequest request)
    {
        try {
            if (request.getBulkOrderId() == null || request.getBulkOrderId().isEmpty()) {
                return error("订单号不能为空");
            }
            int result = cgoBulkOrderInfoService.updateOrderRemark(request.getBulkOrderId(), request.getRemark());
            if (result > 0) {
                return success("订单备注更新成功");
            } else {
                return error("订单备注更新失败");
            }
        } catch (Exception e) {
            logger.error("更新订单备注时发生错误: ", e);
            return error("订单备注更新失败，请联系管理员");
        }
    }

    /**
     * 模糊匹配订单号查询订单列表
     */
    @ApiOperation("模糊匹配订单号查询订单列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrder:list')")
    @GetMapping("/searchByOrderId")
    public TableDataInfo searchByOrderId(@RequestParam("orderIdKeyword") String orderIdKeyword)
    {
        try {
            startPage();
            List<CgoBulkOrderInfo> list = cgoBulkOrderInfoService.selectCgoBulkOrderInfoByOrderIdLike(orderIdKeyword);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("模糊匹配订单号查询订单列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

}
