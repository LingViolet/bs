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

import com.uie.entity.XueshengxuefenEntity;
import com.uie.entity.view.XueshengxuefenView;

import com.uie.service.XueshengxuefenService;
import com.uie.service.TokenService;
import com.uie.utils.PageUtils;
import com.uie.utils.R;
import com.uie.utils.MPUtil;
import com.uie.utils.MapUtils;
import com.uie.utils.CommonUtil;
import java.io.IOException;

/**
 * 学生学分
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
@RestController
@RequestMapping("/xueshengxuefen")
public class XueshengxuefenController {
    @Autowired
    private XueshengxuefenService xueshengxuefenService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XueshengxuefenEntity xueshengxuefen,
                                                                                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("xuesheng")) {
                    xueshengxuefen.setXueshengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                QueryWrapper<XueshengxuefenEntity> ew = new QueryWrapper<XueshengxuefenEntity>();
                                                                                                                                                                                                                                                                                                    
        //authTable:是
        
        
        PageUtils page = xueshengxuefenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xueshengxuefen), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XueshengxuefenEntity xueshengxuefen,
		HttpServletRequest request){
        QueryWrapper<XueshengxuefenEntity> ew = new QueryWrapper<XueshengxuefenEntity>();

		PageUtils page = xueshengxuefenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xueshengxuefen), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XueshengxuefenEntity xueshengxuefen){
       	QueryWrapper<XueshengxuefenEntity> ew = new QueryWrapper<XueshengxuefenEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xueshengxuefen, "xueshengxuefen"));
        return R.ok().put("data", xueshengxuefenService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XueshengxuefenEntity xueshengxuefen){
        QueryWrapper< XueshengxuefenEntity> ew = new QueryWrapper< XueshengxuefenEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xueshengxuefen, "xueshengxuefen"));
		XueshengxuefenView xueshengxuefenView =  xueshengxuefenService.selectView(ew);
		return R.ok("查询学生学分成功").put("data", xueshengxuefenView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XueshengxuefenEntity xueshengxuefen = xueshengxuefenService.getById(id);
		xueshengxuefen = xueshengxuefenService.selectView(new QueryWrapper<XueshengxuefenEntity>().eq("id", id));
        return R.ok().put("data", xueshengxuefen);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XueshengxuefenEntity xueshengxuefen = xueshengxuefenService.getById(id);
		xueshengxuefen = xueshengxuefenService.selectView(new QueryWrapper<XueshengxuefenEntity>().eq("id", id));
        return R.ok().put("data", xueshengxuefen);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XueshengxuefenEntity xueshengxuefen, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xueshengxuefen);
        xueshengxuefenService.save(xueshengxuefen);
        return R.ok().put("data",xueshengxuefen.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XueshengxuefenEntity xueshengxuefen, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xueshengxuefen);
        xueshengxuefenService.save(xueshengxuefen);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XueshengxuefenEntity xueshengxuefen, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xueshengxuefen);
        xueshengxuefenService.updateById(xueshengxuefen);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<XueshengxuefenEntity> list = new ArrayList<XueshengxuefenEntity>();
        for(Long id : ids) {
            XueshengxuefenEntity xueshengxuefen = xueshengxuefenService.getById(id);
            xueshengxuefen.setSfsh(sfsh);
            xueshengxuefen.setShhf(shhf);
            list.add(xueshengxuefen);
        }
        xueshengxuefenService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xueshengxuefenService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
