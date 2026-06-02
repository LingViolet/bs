package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.ZhuanyeEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.ZhuanyeView;


/**
 * 专业
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
public interface ZhuanyeService extends IService<ZhuanyeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuanyeView> selectListView(QueryWrapper<ZhuanyeEntity> wrapper);
   	
   	ZhuanyeView selectView(@Param("ew") QueryWrapper<ZhuanyeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuanyeEntity> wrapper);
   	

}

