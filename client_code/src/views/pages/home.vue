<template>
	<div>
		<div class="home_box">
			<!-- 电竞赛事首页展示 -->
			<div class="homeList_view">
				<div class="homeList_title">
                    <span>电竞赛事展示</span>
                </div>
				<div class="categoryList">
					<div class="item" @click="jingsaixiangmuCategoryChange(-1)" style="cursor: pointer" :class="{active:jingsaixiangmu_index==-1}">全部</div>
					<div class="item" v-for="(item,index) in jingsaixiangmuCategorys" @click="jingsaixiangmuCategoryChange(index)" :class="{active:jingsaixiangmu_index==index}" style="cursor: pointer">
						{{item}}
					</div>
				</div>
				<div class="homeList">
					<div class="item" v-for="(item,index) in jingsaixiangmuHomeList" :key="index" @click="detailClick('jingsaixiangmu',item.id)">
						<div class="img-box">
							<img v-if="isHttp(item.jingsaitupian)" :src="item.jingsaitupian.split(',')[0]" alt="">
							<img v-else :src="item.jingsaitupian?$config.url + item.jingsaitupian.split(',')[0]:''" alt="">
						</div>
						<div class="content-box">
							<div class="title">
								{{item.jingsaimingcheng}}
							</div>
							<div class="title">
								赛事级别：{{item.jingsaidengji}}
							</div>
						</div>
					</div>
				</div>
				<div class="homeList_more_view" @click="moreClick('jingsaixiangmu')">
					<span class="homeList_more_text">查看更多 +</span>
				</div>
			</div>
			<div class="appendBox1"></div>
		</div>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//电竞赛事首页展示
	const jingsaixiangmuCategorys = ref([])
	const jingsaixiangmu_index = ref(-1)
	const getjingsaixiangmuCategorys = () => {
		context?.$http({
			url: 'option/xiangmufenlei/xiangmufenlei',
			method: 'get'
		}).then(res => {
			jingsaixiangmuCategorys.value = res.data.data
		})
	}
	getjingsaixiangmuCategorys()
	const jingsaixiangmuCategoryChange = (index)=>{
		jingsaixiangmu_index.value = index
		getjingsaixiangmuHomeList()
	}
	const jingsaixiangmuHomeList = ref([])
	const getjingsaixiangmuHomeList = () => {
		let params = {
			page: 1,
			limit: 4,
            sort:'id',
            order:'desc',
		}
		if(jingsaixiangmu_index.value>=0){
            params.xiangmufenlei = jingsaixiangmuCategorys.value[jingsaixiangmu_index.value]
		}
		context?.$http({
			url: 'jingsaixiangmu/list',
			method: 'get',
			params: params
		}).then(res => {
			jingsaixiangmuHomeList.value = res.data.data.list
			jingsaixiangmuHomeList.value.forEach(item=>{
				if(!isHttp(item.jingsaitupian)){
					item.imgUrls = item.jingsaitupian.split(',').map(item=>context.$config.url+item)
				}
			})
		})
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//电竞赛事首页展示
		getjingsaixiangmuHomeList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1.05) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.homeList_more_view {
			cursor: pointer;
			.homeList_more_text {
			}
		}
	}
	// 首页展示
</style>
<style lang="scss">
.home_box{
    width: 100%;
    margin: 0px auto;
    padding:0 calc((100% - 1200px)/2);
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
}
.home_box .appendBox1{
    width: 100%;
    height:0px;
    background:#f00;
    order:5;
}
/* 总盒子 */
.homeList_view{
    width: 100%;
    margin:20px auto;
    padding: 80px 20px 50px;
    border:1px solid #eee;
    background: #fff;
    position:relative;
    order: 6;
    display:flex;
    flex-wrap:wrap;
    justify-content:space-between;
    align-items: flex-start;
    align-content: flex-start;
}

/* 标题 */
.homeList_view .homeList_title {
	position:absolute;
	top:-6px;
	left:calc((100% - 1200px)/2 + 30px);
}
.homeList_view .homeList_title:after {
	position:absolute;
	content:"";
	display:block;
	width:0;
	height:0;
	border-left:48px solid transparent;
	border-right:100px solid transparent;
	border-top:20px solid var(--theme);
}
.homeList_view .homeList_title span {
	position:relative;
	display:inline-block;
	text-align:center;
	background:var(--theme);
	font-size:18px;
	color:#fff;
	line-height:1;
	padding:15px 8px 10px;
	border-top-right-radius:8px;
	min-width:150px;
}
.homeList_view .homeList_title span:before,.homeList_view .homeList_title span:after {
	position:absolute;
	content:"";
	display:block;
}
.homeList_view .homeList_title span:before {
	background:var(--theme);
	height:6px;
	width:6px;
	left:-6px;
	top:0;
}
.homeList_view .homeList_title span:after {
	background:var(--theme2);
	height:6px;
	width:8px;
	border-radius:4px 4px 0 0;
	left:-8px;
	top:0;
}

/* 分类 */
.homeList_view .categoryList{
    width: 100%;
    background: #fff;
    display: flex;
    flex-wrap: wrap;
    margin:20px auto;
    order:0;
    border:0;
}
.homeList_view .categoryList .item{
    background: none;
    line-height:40px;
    color:#333;
    text-align: center;
    margin:0 20px 10px 0;
    cursor:pointer;
    font-size: 15px;
    padding:0 10px;
    border: 1px solid #eee;
    float:left;
}
.homeList_view .categoryList .item:hover{
    color:var(--theme);
    border: 1px solid var(--theme);
}
.homeList_view .categoryList .item.active{
    color:var(--theme);
    border: 1px solid var(--theme);
}

/* 样式七 总盒子 */
.homeList_view .homeList{
    width: calc(100% - 240px);
    margin: 0;
    display: flex;
    flex-wrap: wrap;
    justify-content:flex-start;
    order:2;
    flex:1;
}
.homeList_view .homeList .item{
    width: calc(50% - 20px);
    margin: 0px 20px 20px 0px;
    padding:10px;
    background: none;
    cursor: pointer;
    overflow:hidden;
    position:relative;
    display:flex;
    flex-wrap:wrap;
    justify-content:space-between;
    border:1px solid #ddd;
}
.homeList_view .homeList .item:nth-child(2n){
    margin-right:0px;
} 

.homeList_view .homeList .item .img-box{
    width: 200px;
    height: 168px;
    overflow: hidden;
    margin: 0px;
    text-align:center;
}
.homeList_view .homeList .item .img-box img{
    width: 100%;
    height: 100%;
    object-fit: cover;
}
.homeList_view .homeList .item .content-box{
    width: calc(100% - 220px);
}

.homeList_view .homeList .item .content-box .title{
    width: 100%;
    line-height: 24px;
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
.homeList_view .homeList .item:hover .content-box .title{
    color: #000;
}
.homeList_view .homeList .item .content-box .price{
    width: 100%;
    text-align:left;
    color: #f00;
    font-size:16px;
}
.homeList_view .homeList .item:hover .content-box .price{
}
.homeList_view .homeList .item .content-box .statistic{
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: flex-start;
    margin:10px 0 0;
}
.homeList_view .homeList .item:hover .content-box .statistic{
    color: #000;
}
.homeList_view .homeList .item .content-box .statistic .iconfont{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .num{
    color: inherit;
}
.homeList_view .homeList .item .content-box .statistic .like{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .collect{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .clickNum{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}

/* 更多 */
.homeList_view .homeList_more_view{
    position: absolute;
    top: 15px;
    right: 20px;
    cursor: pointer;
}
.homeList_view .homeList_more_view span{
}
.homeList_view .homeList_more_view .el-icon-d-arrow-right{
}
</style>