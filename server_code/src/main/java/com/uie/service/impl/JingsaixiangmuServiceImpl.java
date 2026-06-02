package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.JingsaixiangmuDao;
import com.uie.entity.JingsaixiangmuEntity;
import com.uie.service.JingsaixiangmuService;
import com.uie.entity.view.JingsaixiangmuView;

@Service("jingsaixiangmuService")
public class JingsaixiangmuServiceImpl extends ServiceImpl<JingsaixiangmuDao, JingsaixiangmuEntity> implements JingsaixiangmuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JingsaixiangmuEntity> page = baseMapper.selectPage(new Query<JingsaixiangmuEntity>(params).getPage(),new QueryWrapper<JingsaixiangmuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JingsaixiangmuEntity> wrapper) {
        Page<JingsaixiangmuEntity> page = baseMapper.selectPage(new Query<JingsaixiangmuEntity>(params).getPage(),wrapper);
        Page<JingsaixiangmuView> pageVo = (Page<JingsaixiangmuView>)page.convert(JingsaixiangmuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<JingsaixiangmuView> selectListView(QueryWrapper<JingsaixiangmuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JingsaixiangmuView selectView(QueryWrapper<JingsaixiangmuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
