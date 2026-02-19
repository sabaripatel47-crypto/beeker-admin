package com.ruoyi.cargo.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoTruckOrderInfo;
import com.ruoyi.cargo.domain.dto.*;
import com.ruoyi.cargo.domain.vo.CgoTruckOrderInfoListVo;
import com.ruoyi.cargo.service.ICgoTruckOrderInfoService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 集卡订单信息Controller
 *
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "集卡订单管理")
@RestController
@RequestMapping("/cargo/truckOrder")
public class CgoTruckOrderController extends BaseController
{
    @Autowired
    private ICgoTruckOrderInfoService cgoTruckOrderInfoService;

    /**
     * 查询集卡订单信息列表
     */
    @ApiOperation("查询集卡订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        try {
            // 不在Controller中调用startPage()，由Service方法内部调用，确保分页信息正确
            startPage();
            List<CgoTruckOrderInfo> list = cgoTruckOrderInfoService.selectCgoTruckOrderInfoListWithExtraFees(cgoTruckOrderInfo);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询集卡订单信息列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出集卡订单信息列表
     */
    @ApiOperation("导出集卡订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:export')")
    @Log(title = "集卡订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        try {
            List<CgoTruckOrderInfo> list = cgoTruckOrderInfoService.selectCgoTruckOrderInfoList(cgoTruckOrderInfo);
            ExcelUtil<CgoTruckOrderInfo> util = new ExcelUtil<CgoTruckOrderInfo>(CgoTruckOrderInfo.class);
            util.exportExcel(response, list, "集卡订单信息数据");
        } catch (Exception e) {
            logger.error("导出集卡订单信息列表失败", e);
        }
    }

    /**
     * 获取集卡订单信息详细信息
     */
    @ApiOperation("获取集卡订单信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckOrderInfoService.selectCgoTruckOrderInfoById(id));
        } catch (Exception e) {
            logger.error("获取集卡订单信息详细信息失败", e);
            return error("获取订单信息失败，请联系管理员");
        }
    }

    /**
     * 根据订单号获取集卡订单信息详细信息
     */
    @ApiOperation("根据订单号获取集卡订单信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:query')")
    @GetMapping(value = "/order/{truckOrderId}")
    public AjaxResult getInfoByOrderId(@PathVariable("truckOrderId") String truckOrderId)
    {
        try {
            return success(cgoTruckOrderInfoService.selectCgoTruckOrderInfoByOrderId(truckOrderId));
        } catch (Exception e) {
            logger.error("根据订单号获取集卡订单信息详细信息失败", e);
            return error("获取订单信息失败，请联系管理员");
        }
    }

    /**
     * 根据客户邮箱获取集卡订单信息列表
     */
    @ApiOperation("根据客户邮箱获取集卡订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:query')")
    @GetMapping(value = "/customer/{customerEmail}")
    public AjaxResult getInfoByCustomerEmail(@PathVariable("customerEmail") String customerEmail)
    {
        try {
            List<CgoTruckOrderInfo> list = cgoTruckOrderInfoService.selectCgoTruckOrderInfoByCustomerEmail(customerEmail);
            return success(list);
        } catch (Exception e) {
            logger.error("根据客户邮箱获取集卡订单信息列表失败", e);
            return error("获取订单信息失败，请联系管理员");
        }
    }

    /**
     * 新增集卡订单信息
     */
    @ApiOperation("新增集卡订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:add')")
    @Log(title = "集卡订单信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        try {
            return toAjax(cgoTruckOrderInfoService.insertCgoTruckOrderInfo(cgoTruckOrderInfo));
        } catch (Exception e) {
            logger.error("新增集卡订单信息失败", e);
            return error("新增订单失败，请联系管理员");
        }
    }

    /**
     * 修改集卡订单信息
     */
    @ApiOperation("修改集卡订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:edit')")
    @Log(title = "集卡订单信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        try {
            return toAjax(cgoTruckOrderInfoService.updateCgoTruckOrderInfo(cgoTruckOrderInfo));
        } catch (Exception e) {
            logger.error("修改集卡订单信息失败", e);
            return error("修改订单失败，请联系管理员");
        }
    }

    /**
     * 删除集卡订单信息
     */
    @ApiOperation("删除集卡订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:remove')")
    @Log(title = "集卡订单信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckOrderInfoService.deleteCgoTruckOrderInfoByIds(ids));
        } catch (Exception e) {
            logger.error("删除集卡订单信息失败", e);
            return error("删除订单失败，请联系管理员");
        }
    }

    /**
     * 集卡计算价格
     */
    @ApiOperation("集卡计算价格")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:quotation')")
    @Log(title = "集卡计算价格", businessType = BusinessType.OTHER)
    @PostMapping("/quotation")
    public AjaxResult quotation(@RequestBody TruckQuotationRequest request)
    {
        try {
            TruckQuotationResponse response = cgoTruckOrderInfoService.quotation(request);
            if (response.getSuccess()) {
                return success(response);
            } else {
                return error(response.getErrorMessage());
            }
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("集卡计算价格失败", e);
            return error("询价失败，请联系管理员");
        }
    }

    /**
     * 集卡下单
     */
    @ApiOperation("集卡下单")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:create')")
    @Log(title = "集卡下单", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult createOrder(@RequestBody TruckQuotationRequest request)
    {
        try {
            TruckQuotationResponse response = cgoTruckOrderInfoService.createOrder(request);
            if (response.getSuccess()) {
                return success(response);
            } else {
                return error(response.getErrorMessage());
            }
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("集卡下单失败", e);
            return error("下单失败，请联系管理员");
        }
    }

    /**
     * 更新订单状态
     */
    @ApiOperation("更新订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:edit')")
    @Log(title = "更新订单状态", businessType = BusinessType.UPDATE)
    @PutMapping("/status")
    public AjaxResult updateOrderStatus(@RequestBody UpdateTruckOrderStatusRequest request)
    {
        try {
            int result = cgoTruckOrderInfoService.updateOrderStatus(
                request.getTruckOrderId(),
                request.getStatus(),
                request.getStatusInfo()
            );
            if (result == -1) {
                return error("状态流转不允许，当前状态不能流转到目标状态");
            }
            if (result == -2) {
                return error("当前询价记录已过期，请重新询价下单");
            }
            return toAjax(result);
        } catch (Exception e) {
            logger.error("更新订单状态失败", e);
            return error("更新订单状态失败，请联系管理员");
        }
    }

    /**
     * 取消订单
     */
    @ApiOperation("取消订单")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:cancel')")
    @Log(title = "取消订单", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel")
    public AjaxResult cancelOrder(@RequestBody CancelTruckOrderRequest request)
    {
        try {
            int result = cgoTruckOrderInfoService.cancelOrder(
                request.getTruckOrderId(),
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
            logger.error("取消订单失败", e);
            return error("取消订单失败，请联系管理员");
        }
    }

    /**
     * 审核取消订单
     */
    @ApiOperation("审核取消订单")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:review')")
    @Log(title = "审核取消订单", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewCancel")
    public AjaxResult reviewCancelOrder(@RequestBody ReviewCancelOrderRequest request)
    {
        try {
            int result = cgoTruckOrderInfoService.reviewCancelOrder(
                request.getTruckOrderId(),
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
            logger.error("审核取消订单失败", e);
            return error("审核取消订单失败，请联系管理员");
        }
    }

    /**
     * 添加额外费用
     */
    @ApiOperation("添加额外费用")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:edit')")
    @Log(title = "添加额外费用", businessType = BusinessType.UPDATE)
    @PostMapping("/addExtraFee")
    public AjaxResult addExtraFee(@RequestBody AddTruckExtraFeeRequest request)
    {
        try {
            int result = cgoTruckOrderInfoService.addExtraFee(
                request.getTruckOrderId(),
                request.getFeeType(),
                request.getFeeAmount(),
                request.getFeeRemark()
            );
            return toAjax(result);
        } catch (Exception e) {
            logger.error("添加额外费用失败", e);
            return error("添加额外费用失败，请联系管理员");
        }
    }

    /**
     * 获取订单额外费用列表
     */
    @ApiOperation("获取订单额外费用列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:query')")
    @GetMapping("/extraFees/{truckOrderId}")
    public AjaxResult getExtraFees(@PathVariable("truckOrderId") String truckOrderId)
    {
        try {
            List<Map<String, Object>> extraFees = cgoTruckOrderInfoService.getOrderExtraFees(truckOrderId);
            return success(extraFees);
        } catch (Exception e) {
            logger.error("获取订单额外费用列表失败", e);
            return error("获取额外费用列表失败，请联系管理员");
        }
    }

    /**
     * 删除额外费用
     */
    @ApiOperation("删除额外费用")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:edit')")
    @Log(title = "删除额外费用", businessType = BusinessType.DELETE)
    @DeleteMapping("/deleteExtraFee")
    public AjaxResult deleteExtraFee(@RequestBody AddTruckExtraFeeRequest request)
    {
        try {
            int result = cgoTruckOrderInfoService.deleteExtraFee(
                request.getTruckOrderId(),
                request.getFeeType(),
                request.getFeeAmount(),
                request.getFeeRemark()
            );
            return toAjax(result);
        } catch (Exception e) {
            logger.error("删除额外费用失败", e);
            return error("删除额外费用失败，请联系管理员");
        }
    }

    /**
     * 更新订单备注
     */
    @ApiOperation("更新订单备注")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:edit')")
    @Log(title = "更新订单备注", businessType = BusinessType.UPDATE)
    @PutMapping("/remark")
    public AjaxResult updateOrderRemark(@RequestBody UpdateTruckOrderRemarkRequest request)
    {
        try {
            if (request.getTruckOrderId() == null || request.getTruckOrderId().isEmpty()) {
                return error("订单号不能为空");
            }
            int result = cgoTruckOrderInfoService.updateOrderRemark(request.getTruckOrderId(), request.getRemark());
            if (result > 0) {
                return success("订单备注更新成功");
            } else {
                return error("订单备注更新失败");
            }
        } catch (Exception e) {
            logger.error("更新订单备注失败", e);
            return error("更新订单备注失败，请联系管理员");
        }
    }

    /**
     * 模糊匹配订单号查询订单列表
     */
    @ApiOperation("模糊匹配订单号查询订单列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrder:list')")
    @GetMapping("/searchByOrderId")
    public TableDataInfo searchByOrderId(@RequestParam("orderIdKeyword") String orderIdKeyword)
    {
        try {
            startPage();
            List<CgoTruckOrderInfo> list = cgoTruckOrderInfoService.selectCgoTruckOrderInfoByOrderIdLike(orderIdKeyword);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("模糊匹配订单号查询订单列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

}
