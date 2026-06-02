package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.BaomingxiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.BaomingxiangmuView;


/**
 * 报名项目
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface BaomingxiangmuService extends IService<BaomingxiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BaomingxiangmuView> selectListView(QueryWrapper<BaomingxiangmuEntity> wrapper);
   	
   	BaomingxiangmuView selectView(@Param("ew") QueryWrapper<BaomingxiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<BaomingxiangmuEntity> wrapper);
   	

}

