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
import com.uie.entity.TokenEntity;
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

    @Autowired
    private TokenService tokenService;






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

    /**
     * 基于协同过滤思想的赛事推荐
     */
	@IgnoreAuth
    @RequestMapping("/recommend")
    public R recommend(@RequestParam(defaultValue = "4") Integer limit, HttpServletRequest request){
        String username = request.getSession().getAttribute("username") == null ? null : request.getSession().getAttribute("username").toString();
        String token = request.getHeader("Token");
        if (StringUtils.isBlank(username) && StringUtils.isNotBlank(token)) {
            TokenEntity tokenEntity = tokenService.getTokenEntity(token);
            if (tokenEntity != null && "xuesheng".equals(tokenEntity.getTablename())) {
                username = tokenEntity.getUsername();
            }
        }
        List<JingsaixiangmuEntity> projectList = jingsaixiangmuService.list(new QueryWrapper<JingsaixiangmuEntity>().orderByDesc("id"));
        List<BaomingxiangmuEntity> applyList = baomingxiangmuService.list();
        Map<Long, JingsaixiangmuEntity> projectIdMap = new HashMap<Long, JingsaixiangmuEntity>();
        Map<String, JingsaixiangmuEntity> projectNameMap = new HashMap<String, JingsaixiangmuEntity>();
        Set<Long> appliedProjectIds = new HashSet<Long>();
        Set<String> appliedProjectNames = new HashSet<String>();
        Set<String> preferredCategories = new HashSet<String>();
        Map<Long, Integer> recommendScoreMap = new HashMap<Long, Integer>();
        Map<String, Integer> hotScoreMap = new HashMap<String, Integer>();

        for (JingsaixiangmuEntity project : projectList) {
            projectIdMap.put(project.getId(), project);
            if (StringUtils.isNotBlank(project.getJingsaimingcheng())) {
                projectNameMap.put(project.getJingsaimingcheng(), project);
            }
        }

        for (BaomingxiangmuEntity apply : applyList) {
            JingsaixiangmuEntity project = getProjectByApply(apply, projectIdMap, projectNameMap);
            if (project == null) {
                continue;
            }
            hotScoreMap.put(project.getJingsaimingcheng(), hotScoreMap.getOrDefault(project.getJingsaimingcheng(), 0) + 1);
            if (StringUtils.isNotBlank(username) && username.equals(apply.getXueshengzhanghao())) {
                appliedProjectIds.add(project.getId());
                appliedProjectNames.add(project.getJingsaimingcheng());
                if (StringUtils.isNotBlank(project.getXiangmufenlei())) {
                    preferredCategories.add(project.getXiangmufenlei());
                }
            }
        }

        if (StringUtils.isNotBlank(username) && !preferredCategories.isEmpty()) {
            for (BaomingxiangmuEntity apply : applyList) {
                if (username.equals(apply.getXueshengzhanghao())) {
                    continue;
                }
                JingsaixiangmuEntity project = getProjectByApply(apply, projectIdMap, projectNameMap);
                if (project == null || !preferredCategories.contains(project.getXiangmufenlei())) {
                    continue;
                }
                if (appliedProjectIds.contains(project.getId()) || appliedProjectNames.contains(project.getJingsaimingcheng())) {
                    continue;
                }
                recommendScoreMap.put(project.getId(), recommendScoreMap.getOrDefault(project.getId(), 0) + 1);
            }
        }

        List<JingsaixiangmuEntity> recommendList = new ArrayList<JingsaixiangmuEntity>();
        projectList.stream()
                .filter(project -> recommendScoreMap.containsKey(project.getId()))
                .sorted((a, b) -> recommendScoreMap.get(b.getId()) - recommendScoreMap.get(a.getId()))
                .forEach(recommendList::add);

        if (recommendList.size() < limit) {
            Set<Long> selectedProjectIds = new HashSet<Long>();
            for (JingsaixiangmuEntity project : recommendList) {
                selectedProjectIds.add(project.getId());
            }
            List<JingsaixiangmuEntity> hotProjectList = projectList.stream()
                    .filter(project -> !selectedProjectIds.contains(project.getId()))
                    .filter(project -> !appliedProjectIds.contains(project.getId()))
                    .filter(project -> !appliedProjectNames.contains(project.getJingsaimingcheng()))
                    .sorted((a, b) -> hotScoreMap.getOrDefault(b.getJingsaimingcheng(), 0) - hotScoreMap.getOrDefault(a.getJingsaimingcheng(), 0))
                    .collect(java.util.stream.Collectors.toList());
            for (JingsaixiangmuEntity project : hotProjectList) {
                if (recommendList.size() >= limit) {
                    break;
                }
                recommendList.add(project);
            }
        }

        if (recommendList.size() > limit) {
            return R.ok().put("data", new ArrayList<JingsaixiangmuEntity>(recommendList.subList(0, limit)));
        }
        return R.ok().put("data", recommendList);
    }

    private JingsaixiangmuEntity getProjectByApply(BaomingxiangmuEntity apply, Map<Long, JingsaixiangmuEntity> projectIdMap, Map<String, JingsaixiangmuEntity> projectNameMap) {
        if (apply.getCrossrefid() != null && projectIdMap.containsKey(apply.getCrossrefid())) {
            return projectIdMap.get(apply.getCrossrefid());
        }
        if (StringUtils.isNotBlank(apply.getJingsaimingcheng())) {
            return projectNameMap.get(apply.getJingsaimingcheng());
        }
        return null;
    }

    /**
     * 首页轮播推荐赛事
     */
    @IgnoreAuth
    @RequestMapping("/carousel")
    public R carousel(@RequestParam(defaultValue = "5") Integer limit, @RequestParam(defaultValue = "hot") String type){
        List<JingsaixiangmuEntity> projectList = jingsaixiangmuService.list(new QueryWrapper<JingsaixiangmuEntity>().orderByDesc("addtime"));
        List<BaomingxiangmuEntity> applyList = baomingxiangmuService.list();
        Map<Long, Integer> hotScoreMap = new HashMap<Long, Integer>();
        Map<String, Integer> hotNameScoreMap = new HashMap<String, Integer>();
        Map<Long, JingsaixiangmuEntity> projectIdMap = new HashMap<Long, JingsaixiangmuEntity>();
        Map<String, JingsaixiangmuEntity> projectNameMap = new HashMap<String, JingsaixiangmuEntity>();
        Map<Long, Integer> timeWeightMap = new HashMap<Long, Integer>();

        for (int i = 0; i < projectList.size(); i++) {
            JingsaixiangmuEntity project = projectList.get(i);
            projectIdMap.put(project.getId(), project);
            timeWeightMap.put(project.getId(), Math.max(0, projectList.size() - i));
            if (StringUtils.isNotBlank(project.getJingsaimingcheng())) {
                projectNameMap.put(project.getJingsaimingcheng(), project);
            }
        }
        for (BaomingxiangmuEntity apply : applyList) {
            JingsaixiangmuEntity project = getProjectByApply(apply, projectIdMap, projectNameMap);
            if (project == null) {
                continue;
            }
            hotScoreMap.put(project.getId(), hotScoreMap.getOrDefault(project.getId(), 0) + 1);
            hotNameScoreMap.put(project.getJingsaimingcheng(), hotNameScoreMap.getOrDefault(project.getJingsaimingcheng(), 0) + 1);
        }

        if ("hot".equals(type)) {
            projectList.sort((a, b) -> {
                Integer aScore = hotScoreMap.getOrDefault(a.getId(), 0) * 10 + timeWeightMap.getOrDefault(a.getId(), 0);
                Integer bScore = hotScoreMap.getOrDefault(b.getId(), 0) * 10 + timeWeightMap.getOrDefault(b.getId(), 0);
                return bScore - aScore;
            });
        }

        List<Map<String, Object>> carouselList = new ArrayList<Map<String, Object>>();
        for (JingsaixiangmuEntity project : projectList) {
            if (carouselList.size() >= limit) {
                break;
            }
            if (StringUtils.isBlank(project.getJingsaitupian())) {
                continue;
            }
            Map<String, Object> item = new HashMap<String, Object>();
            item.put("id", project.getId());
            item.put("title", project.getJingsaimingcheng());
            item.put("xiangmufenlei", project.getXiangmufenlei());
            item.put("jingsaidengji", project.getJingsaidengji());
            item.put("hotCount", hotNameScoreMap.getOrDefault(project.getJingsaimingcheng(), 0));
            item.put("value", project.getJingsaitupian().split(",")[0]);
            item.put("url", "/index/jingsaixiangmuDetail?id=" + project.getId());
            carouselList.add(item);
        }
        return R.ok().put("data", carouselList);
    }











}
