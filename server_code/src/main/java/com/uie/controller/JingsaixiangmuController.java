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
import com.uie.entity.JingsaixiangmuEntity;
import com.uie.entity.view.JingsaixiangmuView;

import com.uie.service.BaomingxiangmuService;
import com.uie.service.JingsaixiangmuService;
import com.uie.service.TokenService;
import com.uie.utils.PageUtils;
import com.uie.utils.R;
import com.uie.utils.MPUtil;
import com.uie.utils.MapUtils;
import com.uie.utils.CommonUtil;
import java.io.IOException;

/**
 * 竞赛项目
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@RestController
@RequestMapping("/jingsaixiangmu")
public class JingsaixiangmuController {
    @Autowired
    private JingsaixiangmuService jingsaixiangmuService;

    @Autowired
    private BaomingxiangmuService baomingxiangmuService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JingsaixiangmuEntity jingsaixiangmu,
                                                                                                                                HttpServletRequest request){
                                    QueryWrapper<JingsaixiangmuEntity> ew = new QueryWrapper<JingsaixiangmuEntity>();
                                                                                                                                                                                                    
        //authTable:$authTable
        
        
        PageUtils page = jingsaixiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingsaixiangmu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JingsaixiangmuEntity jingsaixiangmu,
		HttpServletRequest request){
        QueryWrapper<JingsaixiangmuEntity> ew = new QueryWrapper<JingsaixiangmuEntity>();

		PageUtils page = jingsaixiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingsaixiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JingsaixiangmuEntity jingsaixiangmu){
       	QueryWrapper<JingsaixiangmuEntity> ew = new QueryWrapper<JingsaixiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jingsaixiangmu, "jingsaixiangmu"));
        return R.ok().put("data", jingsaixiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JingsaixiangmuEntity jingsaixiangmu){
        QueryWrapper< JingsaixiangmuEntity> ew = new QueryWrapper< JingsaixiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jingsaixiangmu, "jingsaixiangmu"));
		JingsaixiangmuView jingsaixiangmuView =  jingsaixiangmuService.selectView(ew);
		return R.ok("查询竞赛项目成功").put("data", jingsaixiangmuView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JingsaixiangmuEntity jingsaixiangmu = jingsaixiangmuService.getById(id);
		jingsaixiangmu = jingsaixiangmuService.selectView(new QueryWrapper<JingsaixiangmuEntity>().eq("id", id));
        return R.ok().put("data", jingsaixiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JingsaixiangmuEntity jingsaixiangmu = jingsaixiangmuService.getById(id);
		jingsaixiangmu = jingsaixiangmuService.selectView(new QueryWrapper<JingsaixiangmuEntity>().eq("id", id));
        return R.ok().put("data", jingsaixiangmu);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JingsaixiangmuEntity jingsaixiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingsaixiangmu);
        jingsaixiangmuService.save(jingsaixiangmu);
        return R.ok().put("data",jingsaixiangmu.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JingsaixiangmuEntity jingsaixiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jingsaixiangmu);
        jingsaixiangmuService.save(jingsaixiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JingsaixiangmuEntity jingsaixiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingsaixiangmu);
        jingsaixiangmuService.updateById(jingsaixiangmu);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jingsaixiangmuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 竞赛项目参加人数统计
     */
    @RequestMapping("/participantStats")
    public R participantStats(){
        List<JingsaixiangmuEntity> projectList = jingsaixiangmuService.list(new QueryWrapper<JingsaixiangmuEntity>().orderByAsc("id"));
        List<BaomingxiangmuEntity> applyList = baomingxiangmuService.list();
        List<Map<String, Object>> statsList = new ArrayList<Map<String, Object>>();
        Map<Long, Map<String, Object>> idStatsMap = new HashMap<Long, Map<String, Object>>();
        Map<String, Map<String, Object>> nameStatsMap = new HashMap<String, Map<String, Object>>();
        int totalCount = 0;
        int approvedCount = 0;
        int pendingCount = 0;
        int rejectedCount = 0;

        for (JingsaixiangmuEntity project : projectList) {
            Map<String, Object> stat = new HashMap<String, Object>();
            stat.put("id", project.getId());
            stat.put("jingsaimingcheng", project.getJingsaimingcheng());
            stat.put("jingsaidengji", project.getJingsaidengji());
            stat.put("xiangmufenlei", project.getXiangmufenlei());
            stat.put("jingsairenshu", project.getJingsairenshu());
            stat.put("total", 0);
            stat.put("approved", 0);
            stat.put("pending", 0);
            stat.put("rejected", 0);
            statsList.add(stat);
            idStatsMap.put(project.getId(), stat);
            if (StringUtils.isNotBlank(project.getJingsaimingcheng())) {
                nameStatsMap.put(project.getJingsaimingcheng(), stat);
            }
        }

        for (BaomingxiangmuEntity apply : applyList) {
            Map<String, Object> stat = null;
            if (apply.getCrossrefid() != null) {
                stat = idStatsMap.get(apply.getCrossrefid());
            }
            if (stat == null && StringUtils.isNotBlank(apply.getJingsaimingcheng())) {
                stat = nameStatsMap.get(apply.getJingsaimingcheng());
            }
            if (stat == null) {
                continue;
            }

            stat.put("total", (Integer) stat.get("total") + 1);
            totalCount++;
            if ("是".equals(apply.getSfsh())) {
                stat.put("approved", (Integer) stat.get("approved") + 1);
                approvedCount++;
            } else if ("否".equals(apply.getSfsh())) {
                stat.put("rejected", (Integer) stat.get("rejected") + 1);
                rejectedCount++;
            } else {
                stat.put("pending", (Integer) stat.get("pending") + 1);
                pendingCount++;
            }
        }

        Map<String, Object> summary = new HashMap<String, Object>();
        summary.put("projectCount", projectList.size());
        summary.put("totalCount", totalCount);
        summary.put("approvedCount", approvedCount);
        summary.put("pendingCount", pendingCount);
        summary.put("rejectedCount", rejectedCount);

        return R.ok().put("data", statsList).put("summary", summary);
    }











}
