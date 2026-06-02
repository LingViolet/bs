package com.uie.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import jakarta.servlet.http.HttpServletRequest;

import com.uie.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.uie.annotation.IgnoreAuth;

import com.uie.entity.CuowufankuiEntity;
import com.uie.entity.view.CuowufankuiView;

import com.uie.service.CuowufankuiService;
import com.uie.service.TokenService;
import com.uie.utils.PageUtils;
import com.uie.utils.R;
import com.uie.utils.MPUtil;
import com.uie.utils.MapUtils;
import com.uie.utils.CommonUtil;
import java.io.IOException;

/**
 * 错误反馈
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@RestController
@RequestMapping("/cuowufankui")
public class CuowufankuiController {
    @Autowired
    private CuowufankuiService cuowufankuiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CuowufankuiEntity cuowufankui,
                                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                if(tableName.equals("xuesheng")) {
                    cuowufankui.setXueshengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                QueryWrapper<CuowufankuiEntity> ew = new QueryWrapper<CuowufankuiEntity>();
                                                                                                                                                                                                                                                            
        //authTable:是
        
        
        PageUtils page = cuowufankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cuowufankui), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CuowufankuiEntity cuowufankui,
		HttpServletRequest request){
        QueryWrapper<CuowufankuiEntity> ew = new QueryWrapper<CuowufankuiEntity>();

		PageUtils page = cuowufankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cuowufankui), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CuowufankuiEntity cuowufankui){
       	QueryWrapper<CuowufankuiEntity> ew = new QueryWrapper<CuowufankuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cuowufankui, "cuowufankui"));
        return R.ok().put("data", cuowufankuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CuowufankuiEntity cuowufankui){
        QueryWrapper< CuowufankuiEntity> ew = new QueryWrapper< CuowufankuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cuowufankui, "cuowufankui"));
		CuowufankuiView cuowufankuiView =  cuowufankuiService.selectView(ew);
		return R.ok("查询错误反馈成功").put("data", cuowufankuiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CuowufankuiEntity cuowufankui = cuowufankuiService.getById(id);
		cuowufankui = cuowufankuiService.selectView(new QueryWrapper<CuowufankuiEntity>().eq("id", id));
        return R.ok().put("data", cuowufankui);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CuowufankuiEntity cuowufankui = cuowufankuiService.getById(id);
		cuowufankui = cuowufankuiService.selectView(new QueryWrapper<CuowufankuiEntity>().eq("id", id));
        return R.ok().put("data", cuowufankui);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CuowufankuiEntity cuowufankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cuowufankui);
        cuowufankuiService.save(cuowufankui);
        return R.ok().put("data",cuowufankui.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CuowufankuiEntity cuowufankui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cuowufankui);
        cuowufankuiService.save(cuowufankui);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CuowufankuiEntity cuowufankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cuowufankui);
        cuowufankuiService.updateById(cuowufankui);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cuowufankuiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
