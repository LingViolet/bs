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

import com.uie.entity.XiangmufenleiEntity;
import com.uie.entity.view.XiangmufenleiView;

import com.uie.service.XiangmufenleiService;
import com.uie.service.TokenService;
import com.uie.utils.PageUtils;
import com.uie.utils.R;
import com.uie.utils.MPUtil;
import com.uie.utils.MapUtils;
import com.uie.utils.CommonUtil;
import java.io.IOException;

/**
 * 项目分类
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@RestController
@RequestMapping("/xiangmufenlei")
public class XiangmufenleiController {
    @Autowired
    private XiangmufenleiService xiangmufenleiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XiangmufenleiEntity xiangmufenlei,
                                            HttpServletRequest request){
                                    QueryWrapper<XiangmufenleiEntity> ew = new QueryWrapper<XiangmufenleiEntity>();
                                                        
        //authTable:$authTable
        
        
        PageUtils page = xiangmufenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiangmufenlei), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XiangmufenleiEntity xiangmufenlei,
		HttpServletRequest request){
        QueryWrapper<XiangmufenleiEntity> ew = new QueryWrapper<XiangmufenleiEntity>();

		PageUtils page = xiangmufenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiangmufenlei), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XiangmufenleiEntity xiangmufenlei){
       	QueryWrapper<XiangmufenleiEntity> ew = new QueryWrapper<XiangmufenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xiangmufenlei, "xiangmufenlei"));
        return R.ok().put("data", xiangmufenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XiangmufenleiEntity xiangmufenlei){
        QueryWrapper< XiangmufenleiEntity> ew = new QueryWrapper< XiangmufenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xiangmufenlei, "xiangmufenlei"));
		XiangmufenleiView xiangmufenleiView =  xiangmufenleiService.selectView(ew);
		return R.ok("查询项目分类成功").put("data", xiangmufenleiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XiangmufenleiEntity xiangmufenlei = xiangmufenleiService.getById(id);
		xiangmufenlei = xiangmufenleiService.selectView(new QueryWrapper<XiangmufenleiEntity>().eq("id", id));
        return R.ok().put("data", xiangmufenlei);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XiangmufenleiEntity xiangmufenlei = xiangmufenleiService.getById(id);
		xiangmufenlei = xiangmufenleiService.selectView(new QueryWrapper<XiangmufenleiEntity>().eq("id", id));
        return R.ok().put("data", xiangmufenlei);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XiangmufenleiEntity xiangmufenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiangmufenlei);
        xiangmufenleiService.save(xiangmufenlei);
        return R.ok().put("data",xiangmufenlei.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XiangmufenleiEntity xiangmufenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xiangmufenlei);
        xiangmufenleiService.save(xiangmufenlei);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XiangmufenleiEntity xiangmufenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiangmufenlei);
        xiangmufenleiService.updateById(xiangmufenlei);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xiangmufenleiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
