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

import com.uie.entity.BaomingxiangmuEntity;
import com.uie.entity.view.BaomingxiangmuView;

import com.uie.service.BaomingxiangmuService;
import com.uie.service.TokenService;
import com.uie.utils.PageUtils;
import com.uie.utils.R;
import com.uie.utils.MPUtil;
import com.uie.utils.MapUtils;
import com.uie.utils.CommonUtil;
import java.io.IOException;

/**
 * 报名项目
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@RestController
@RequestMapping("/baomingxiangmu")
public class BaomingxiangmuController {
    @Autowired
    private BaomingxiangmuService baomingxiangmuService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BaomingxiangmuEntity baomingxiangmu,
                                                                                                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                                                        if(tableName.equals("xuesheng")) {
                    baomingxiangmu.setXueshengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            QueryWrapper<BaomingxiangmuEntity> ew = new QueryWrapper<BaomingxiangmuEntity>();
                                                                                                                                                                                                                                                                                                                                                                                                        
        //authTable:是
        
        
        PageUtils page = baomingxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baomingxiangmu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,BaomingxiangmuEntity baomingxiangmu,
		HttpServletRequest request){
        QueryWrapper<BaomingxiangmuEntity> ew = new QueryWrapper<BaomingxiangmuEntity>();

		PageUtils page = baomingxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baomingxiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BaomingxiangmuEntity baomingxiangmu){
       	QueryWrapper<BaomingxiangmuEntity> ew = new QueryWrapper<BaomingxiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( baomingxiangmu, "baomingxiangmu"));
        return R.ok().put("data", baomingxiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaomingxiangmuEntity baomingxiangmu){
        QueryWrapper< BaomingxiangmuEntity> ew = new QueryWrapper< BaomingxiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( baomingxiangmu, "baomingxiangmu"));
		BaomingxiangmuView baomingxiangmuView =  baomingxiangmuService.selectView(ew);
		return R.ok("查询报名项目成功").put("data", baomingxiangmuView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BaomingxiangmuEntity baomingxiangmu = baomingxiangmuService.getById(id);
		baomingxiangmu = baomingxiangmuService.selectView(new QueryWrapper<BaomingxiangmuEntity>().eq("id", id));
        return R.ok().put("data", baomingxiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BaomingxiangmuEntity baomingxiangmu = baomingxiangmuService.getById(id);
		baomingxiangmu = baomingxiangmuService.selectView(new QueryWrapper<BaomingxiangmuEntity>().eq("id", id));
        return R.ok().put("data", baomingxiangmu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody BaomingxiangmuEntity baomingxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baomingxiangmu);
        baomingxiangmuService.save(baomingxiangmu);
        return R.ok().put("data",baomingxiangmu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody BaomingxiangmuEntity baomingxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(baomingxiangmu);
        baomingxiangmuService.save(baomingxiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody BaomingxiangmuEntity baomingxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baomingxiangmu);
        baomingxiangmuService.updateById(baomingxiangmu);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<BaomingxiangmuEntity> list = new ArrayList<BaomingxiangmuEntity>();
        for(Long id : ids) {
            BaomingxiangmuEntity baomingxiangmu = baomingxiangmuService.getById(id);
            baomingxiangmu.setSfsh(sfsh);
            baomingxiangmu.setShhf(shhf);
            list.add(baomingxiangmu);
        }
        baomingxiangmuService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        baomingxiangmuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
