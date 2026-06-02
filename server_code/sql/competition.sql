-- MySQL dump 10.13  Distrib 5.7.44, for Linux (x86_64)
--
-- Host: localhost    Database: competition
-- ------------------------------------------------------
-- Server version	5.7.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `competition`
--

/*!40000 DROP DATABASE IF EXISTS `competition`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `competition` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `competition`;

--
-- Table structure for table `banji`
--

DROP TABLE IF EXISTS `banji`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `banji` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  PRIMARY KEY (`id`),
  UNIQUE KEY `banji` (`banji`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='班级';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `banji`
--

LOCK TABLES `banji` WRITE;
/*!40000 ALTER TABLE `banji` DISABLE KEYS */;
INSERT INTO `banji` VALUES (1,'2025-05-06 07:36:21','班级1'),(2,'2025-05-06 07:36:21','班级2'),(3,'2025-05-06 07:36:21','班级3'),(4,'2025-05-06 07:36:21','班级4'),(5,'2025-05-06 07:36:21','班级5'),(6,'2025-05-06 07:36:21','班级6'),(7,'2025-05-06 07:36:21','班级7'),(8,'2025-05-06 07:36:21','班级8'),(9,'2025-05-06 07:36:21','班级9'),(10,'2025-05-06 07:36:21','班级10'),(11,'2025-05-06 07:47:32','111');
/*!40000 ALTER TABLE `banji` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `baomingxiangmu`
--

DROP TABLE IF EXISTS `baomingxiangmu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `baomingxiangmu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jingsaimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '竞赛名称',
  `jingsaidengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '竞赛等级',
  `xiangmufenlei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '项目分类',
  `jingsaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '竞赛图片',
  `jingsairenshu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '竞赛人数',
  `jingsaishijian` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '竞赛时间',
  `fujian` longtext COLLATE utf8mb4_unicode_ci COMMENT '附件',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `xueshengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生账号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  `crossuserid` bigint(20) DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint(20) DEFAULT NULL COMMENT '跨表主键id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报名项目';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `baomingxiangmu`
--

LOCK TABLES `baomingxiangmu` WRITE;
/*!40000 ALTER TABLE `baomingxiangmu` DISABLE KEYS */;
INSERT INTO `baomingxiangmu` VALUES (1,'2025-05-06 07:36:20','竞赛名称1','国家级','项目分类1','file/baomingxiangmuJingsaitupian1.jpg,file/baomingxiangmuJingsaitupian2.jpg,file/baomingxiangmuJingsaitupian3.jpg','竞赛人数1','竞赛时间1','','是','','学生账号1','学生姓名1','专业1','班级1',1,1),(2,'2025-05-06 07:36:20','竞赛名称2','国家级','项目分类2','file/baomingxiangmuJingsaitupian2.jpg,file/baomingxiangmuJingsaitupian3.jpg,file/baomingxiangmuJingsaitupian4.jpg','竞赛人数2','竞赛时间2','','是','','学生账号2','学生姓名2','专业2','班级2',2,2),(3,'2025-05-06 07:36:20','竞赛名称3','国家级','项目分类3','file/baomingxiangmuJingsaitupian3.jpg,file/baomingxiangmuJingsaitupian4.jpg,file/baomingxiangmuJingsaitupian5.jpg','竞赛人数3','竞赛时间3','','是','','学生账号3','学生姓名3','专业3','班级3',3,3),(4,'2025-05-06 07:36:20','竞赛名称4','国家级','项目分类4','file/baomingxiangmuJingsaitupian4.jpg,file/baomingxiangmuJingsaitupian5.jpg,file/baomingxiangmuJingsaitupian6.jpg','竞赛人数4','竞赛时间4','','是','','学生账号4','学生姓名4','专业4','班级4',4,4),(5,'2025-05-06 07:36:20','竞赛名称5','国家级','项目分类5','file/baomingxiangmuJingsaitupian5.jpg,file/baomingxiangmuJingsaitupian6.jpg,file/baomingxiangmuJingsaitupian7.jpg','竞赛人数5','竞赛时间5','','是','','学生账号5','学生姓名5','专业5','班级5',5,5),(6,'2025-05-06 07:36:20','竞赛名称6','国家级','项目分类6','file/baomingxiangmuJingsaitupian6.jpg,file/baomingxiangmuJingsaitupian7.jpg,file/baomingxiangmuJingsaitupian8.jpg','竞赛人数6','竞赛时间6','','是','','学生账号6','学生姓名6','专业6','班级6',6,6),(7,'2025-05-06 07:36:20','竞赛名称7','国家级','项目分类7','file/baomingxiangmuJingsaitupian7.jpg,file/baomingxiangmuJingsaitupian8.jpg,file/baomingxiangmuJingsaitupian9.jpg','竞赛人数7','竞赛时间7','','是','','学生账号7','学生姓名7','专业7','班级7',7,7),(8,'2025-05-06 07:36:20','竞赛名称8','国家级','项目分类8','file/baomingxiangmuJingsaitupian8.jpg,file/baomingxiangmuJingsaitupian9.jpg,file/baomingxiangmuJingsaitupian10.jpg','竞赛人数8','竞赛时间8','','是','','学生账号8','学生姓名8','专业8','班级8',8,8),(9,'2025-05-06 07:36:20','竞赛名称9','国家级','项目分类9','file/baomingxiangmuJingsaitupian9.jpg,file/baomingxiangmuJingsaitupian10.jpg,file/baomingxiangmuJingsaitupian11.jpg','竞赛人数9','竞赛时间9','','是','','学生账号9','学生姓名9','专业9','班级9',9,9),(10,'2025-05-06 07:36:20','竞赛名称10','国家级','项目分类10','file/baomingxiangmuJingsaitupian10.jpg,file/baomingxiangmuJingsaitupian11.jpg,file/baomingxiangmuJingsaitupian12.jpg','竞赛人数10','竞赛时间10','','是','','学生账号10','学生姓名10','专业10','班级10',10,10);
/*!40000 ALTER TABLE `baomingxiangmu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `value` longtext COLLATE utf8mb4_unicode_ci COMMENT '值',
  `url` longtext COLLATE utf8mb4_unicode_ci COMMENT '链接',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='轮播图';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'2025-05-06 07:36:21','swiper1','file/swiperPicture1.jpg',NULL),(2,'2025-05-06 07:36:21','swiper2','file/swiperPicture2.jpg',NULL),(3,'2025-05-06 07:36:21','swiper3','file/swiperPicture3.jpg',NULL);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cuowufankui`
--

DROP TABLE IF EXISTS `cuowufankui`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `cuowufankui` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fankuibiaoti` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '反馈标题',
  `fankuineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '反馈内容',
  `fankuishijian` datetime DEFAULT NULL COMMENT '反馈时间',
  `xueshengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生账号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='错误反馈';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cuowufankui`
--

LOCK TABLES `cuowufankui` WRITE;
/*!40000 ALTER TABLE `cuowufankui` DISABLE KEYS */;
INSERT INTO `cuowufankui` VALUES (1,'2025-05-06 07:36:21','反馈标题1','反馈内容1','2025-05-06 15:36:21','学生账号1','学生姓名1','专业1','班级1',''),(2,'2025-05-06 07:36:21','反馈标题2','反馈内容2','2025-05-06 15:36:21','学生账号2','学生姓名2','专业2','班级2',''),(3,'2025-05-06 07:36:21','反馈标题3','反馈内容3','2025-05-06 15:36:21','学生账号3','学生姓名3','专业3','班级3',''),(4,'2025-05-06 07:36:21','反馈标题4','反馈内容4','2025-05-06 15:36:21','学生账号4','学生姓名4','专业4','班级4',''),(5,'2025-05-06 07:36:21','反馈标题5','反馈内容5','2025-05-06 15:36:21','学生账号5','学生姓名5','专业5','班级5',''),(6,'2025-05-06 07:36:21','反馈标题6','反馈内容6','2025-05-06 15:36:21','学生账号6','学生姓名6','专业6','班级6',''),(7,'2025-05-06 07:36:21','反馈标题7','反馈内容7','2025-05-06 15:36:21','学生账号7','学生姓名7','专业7','班级7',''),(8,'2025-05-06 07:36:21','反馈标题8','反馈内容8','2025-05-06 15:36:21','学生账号8','学生姓名8','专业8','班级8',''),(9,'2025-05-06 07:36:21','反馈标题9','反馈内容9','2025-05-06 15:36:21','学生账号9','学生姓名9','专业9','班级9',''),(10,'2025-05-06 07:36:21','反馈标题10','反馈内容10','2025-05-06 15:36:21','学生账号10','学生姓名10','专业10','班级10','');
/*!40000 ALTER TABLE `cuowufankui` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jingsaixiangmu`
--

DROP TABLE IF EXISTS `jingsaixiangmu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jingsaixiangmu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jingsaimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '竞赛名称',
  `jingsaidengji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '竞赛等级',
  `xiangmufenlei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '项目分类',
  `jingsaitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '竞赛图片',
  `jingsairenshu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '竞赛人数',
  `jingsaiguize` longtext COLLATE utf8mb4_unicode_ci COMMENT '竞赛规则',
  `jingsaishijian` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '竞赛时间',
  `jingsaixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '竞赛详情',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='竞赛项目';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jingsaixiangmu`
--

LOCK TABLES `jingsaixiangmu` WRITE;
/*!40000 ALTER TABLE `jingsaixiangmu` DISABLE KEYS */;
INSERT INTO `jingsaixiangmu` VALUES (1,'2025-05-06 07:36:20','竞赛名称1','国家级','项目分类1','file/jingsaixiangmuJingsaitupian1.jpg,file/jingsaixiangmuJingsaitupian2.jpg,file/jingsaixiangmuJingsaitupian3.jpg','竞赛人数1','竞赛规则1','竞赛时间1','竞赛详情1'),(2,'2025-05-06 07:36:20','竞赛名称2','国家级','项目分类2','file/jingsaixiangmuJingsaitupian2.jpg,file/jingsaixiangmuJingsaitupian3.jpg,file/jingsaixiangmuJingsaitupian4.jpg','竞赛人数2','竞赛规则2','竞赛时间2','竞赛详情2'),(3,'2025-05-06 07:36:20','竞赛名称3','国家级','项目分类3','file/jingsaixiangmuJingsaitupian3.jpg,file/jingsaixiangmuJingsaitupian4.jpg,file/jingsaixiangmuJingsaitupian5.jpg','竞赛人数3','竞赛规则3','竞赛时间3','竞赛详情3'),(4,'2025-05-06 07:36:20','竞赛名称4','国家级','项目分类4','file/jingsaixiangmuJingsaitupian4.jpg,file/jingsaixiangmuJingsaitupian5.jpg,file/jingsaixiangmuJingsaitupian6.jpg','竞赛人数4','竞赛规则4','竞赛时间4','竞赛详情4'),(5,'2025-05-06 07:36:20','竞赛名称5','国家级','项目分类5','file/jingsaixiangmuJingsaitupian5.jpg,file/jingsaixiangmuJingsaitupian6.jpg,file/jingsaixiangmuJingsaitupian7.jpg','竞赛人数5','竞赛规则5','竞赛时间5','竞赛详情5'),(6,'2025-05-06 07:36:20','竞赛名称6','国家级','项目分类6','file/jingsaixiangmuJingsaitupian6.jpg,file/jingsaixiangmuJingsaitupian7.jpg,file/jingsaixiangmuJingsaitupian8.jpg','竞赛人数6','竞赛规则6','竞赛时间6','竞赛详情6'),(7,'2025-05-06 07:36:20','竞赛名称7','国家级','项目分类7','file/jingsaixiangmuJingsaitupian7.jpg,file/jingsaixiangmuJingsaitupian8.jpg,file/jingsaixiangmuJingsaitupian9.jpg','竞赛人数7','竞赛规则7','竞赛时间7','竞赛详情7'),(8,'2025-05-06 07:36:20','竞赛名称8','国家级','项目分类8','file/jingsaixiangmuJingsaitupian8.jpg,file/jingsaixiangmuJingsaitupian9.jpg,file/jingsaixiangmuJingsaitupian10.jpg','竞赛人数8','竞赛规则8','竞赛时间8','竞赛详情8'),(9,'2025-05-06 07:36:20','竞赛名称9','国家级','项目分类9','file/jingsaixiangmuJingsaitupian9.jpg,file/jingsaixiangmuJingsaitupian10.jpg,file/jingsaixiangmuJingsaitupian11.jpg','竞赛人数9','竞赛规则9','竞赛时间9','竞赛详情9'),(10,'2025-05-06 07:36:20','竞赛名称10','国家级','项目分类10','file/jingsaixiangmuJingsaitupian10.jpg,file/jingsaixiangmuJingsaitupian11.jpg,file/jingsaixiangmuJingsaitupian12.jpg','竞赛人数10','竞赛规则10','竞赛时间10','竞赛详情10');
/*!40000 ALTER TABLE `jingsaixiangmu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2025-05-06 07:36:21','[{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"导出\"],\"appFrontIcon\":\"cuIcon-camera\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"导出\"],\"classname\":\"xueshengxuefen\",\"menu\":\"学生学分\",\"menuJump\":\"列表\",\"tableName\":\"xueshengxuefen\"}],\"fontClass\":\"icon-common45\",\"menu\":\"学生学分管理\",\"unicode\":\"&#xef3b;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"导出\",\"导入\"],\"appFrontIcon\":\"cuIcon-medal\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"导出\",\"导入\",\"审核\"],\"classname\":\"xueshengchengji\",\"menu\":\"学生成绩\",\"menuJump\":\"列表\",\"tableName\":\"xueshengchengji\"}],\"fontClass\":\"icon-common20\",\"menu\":\"学生成绩管理\",\"unicode\":\"&#xee02;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-newshot\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"classname\":\"banji\",\"menu\":\"班级\",\"menuJump\":\"列表\",\"tableName\":\"banji\"}],\"fontClass\":\"icon-common31\",\"menu\":\"班级管理\",\"unicode\":\"&#xee48;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-form\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"classname\":\"zhuanye\",\"menu\":\"专业\",\"menuJump\":\"列表\",\"tableName\":\"zhuanye\"}],\"fontClass\":\"icon-common14\",\"menu\":\"专业管理\",\"unicode\":\"&#xedfb;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"报名\"],\"appFrontIcon\":\"cuIcon-list\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"classname\":\"jingsaixiangmu\",\"menu\":\"竞赛项目\",\"menuJump\":\"列表\",\"tableName\":\"jingsaixiangmu\"}],\"fontClass\":\"icon-common41\",\"menu\":\"竞赛项目管理\",\"unicode\":\"&#xeede;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-pic\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"classname\":\"xiangmufenlei\",\"menu\":\"项目分类\",\"menuJump\":\"列表\",\"tableName\":\"xiangmufenlei\"}],\"fontClass\":\"icon-common38\",\"menu\":\"项目分类管理\",\"unicode\":\"&#xeeb2;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-wenzi\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"classname\":\"baomingxiangmu\",\"menu\":\"报名项目\",\"menuJump\":\"列表\",\"tableName\":\"baomingxiangmu\"}],\"fontClass\":\"icon-common29\",\"menu\":\"报名项目管理\",\"unicode\":\"&#xee2e;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-newshot\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\"],\"classname\":\"cuowufankui\",\"menu\":\"错误反馈\",\"menuJump\":\"列表\",\"tableName\":\"cuowufankui\"}],\"fontClass\":\"icon-common22\",\"menu\":\"错误反馈管理\",\"unicode\":\"&#xee04;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\",\"修改\",\"删除\"],\"classname\":\"config\",\"menu\":\"轮播图\",\"menuJump\":\"列表\",\"tableName\":\"config\"}],\"fontClass\":\"icon-common27\",\"menu\":\"轮播图管理\",\"unicode\":\"&#xee2c;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-similar\",\"buttons\":[\"新增\",\"查看\",\"修改\"],\"classname\":\"users\",\"menu\":\"管理员\",\"menuJump\":\"列表\",\"tableName\":\"users\"}],\"fontClass\":\"icon-user1\",\"menu\":\"管理员管理\",\"unicode\":\"&#xef97;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"classname\":\"xuesheng\",\"menu\":\"学生\",\"menuJump\":\"列表\",\"tableName\":\"xuesheng\"}],\"fontClass\":\"icon-user6\",\"menu\":\"学生管理\",\"unicode\":\"&#xef9c;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\",\"报名\"],\"classname\":\"jingsaixiangmu\",\"menu\":\"竞赛项目\",\"menuJump\":\"列表\",\"tableName\":\"jingsaixiangmu\"}],\"menu\":\"竞赛项目管理\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"pathName\":\"users\",\"roleName\":\"管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"导出\"],\"appFrontIcon\":\"cuIcon-camera\",\"buttons\":[\"查看\",\"新增\"],\"classname\":\"xueshengxuefen\",\"menu\":\"学生学分\",\"menuJump\":\"列表\",\"tableName\":\"xueshengxuefen\"}],\"fontClass\":\"icon-common45\",\"menu\":\"学生学分管理\",\"unicode\":\"&#xef3b;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"导出\",\"导入\"],\"appFrontIcon\":\"cuIcon-medal\",\"buttons\":[\"查看\",\"新增\"],\"classname\":\"xueshengchengji\",\"menu\":\"学生成绩\",\"menuJump\":\"列表\",\"tableName\":\"xueshengchengji\"}],\"fontClass\":\"icon-common20\",\"menu\":\"学生成绩管理\",\"unicode\":\"&#xee02;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-wenzi\",\"buttons\":[\"查看\"],\"classname\":\"baomingxiangmu\",\"menu\":\"报名项目\",\"menuJump\":\"列表\",\"tableName\":\"baomingxiangmu\"}],\"fontClass\":\"icon-common29\",\"menu\":\"报名项目管理\",\"unicode\":\"&#xee2e;\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-newshot\",\"buttons\":[\"查看\",\"新增\"],\"classname\":\"cuowufankui\",\"menu\":\"错误反馈\",\"menuJump\":\"列表\",\"tableName\":\"cuowufankui\"}],\"fontClass\":\"icon-common22\",\"menu\":\"错误反馈管理\",\"unicode\":\"&#xee04;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\",\"报名\"],\"classname\":\"jingsaixiangmu\",\"menu\":\"竞赛项目\",\"menuJump\":\"列表\",\"tableName\":\"jingsaixiangmu\"}],\"menu\":\"竞赛项目管理\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"pathName\":\"xuesheng\",\"roleName\":\"学生\",\"tableName\":\"xuesheng\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1746517617882,'111','xuesheng','学生','e4jbasc45ve6moty98uvp35wqdy6bw0s','2025-05-06 07:47:03','2025-05-06 08:47:03'),(2,1,'admin','users','管理员','zmoprk8we65pdhb5l2yc4l24xiqks90n','2025-05-06 07:47:07','2025-05-06 08:47:08');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2025-05-06 07:36:21','admin','admin','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xiangmufenlei`
--

DROP TABLE IF EXISTS `xiangmufenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xiangmufenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmufenlei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '项目分类',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='项目分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xiangmufenlei`
--

LOCK TABLES `xiangmufenlei` WRITE;
/*!40000 ALTER TABLE `xiangmufenlei` DISABLE KEYS */;
INSERT INTO `xiangmufenlei` VALUES (1,'2025-05-06 07:36:20','项目分类1'),(2,'2025-05-06 07:36:20','项目分类2'),(3,'2025-05-06 07:36:20','项目分类3'),(4,'2025-05-06 07:36:20','项目分类4'),(5,'2025-05-06 07:36:20','项目分类5'),(6,'2025-05-06 07:36:20','项目分类6'),(7,'2025-05-06 07:36:20','项目分类7'),(8,'2025-05-06 07:36:20','项目分类8'),(9,'2025-05-06 07:36:20','项目分类9'),(10,'2025-05-06 07:36:20','项目分类10');
/*!40000 ALTER TABLE `xiangmufenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuesheng`
--

DROP TABLE IF EXISTS `xuesheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuesheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xueshengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生姓名',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '专业',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '班级',
  PRIMARY KEY (`id`),
  UNIQUE KEY `xueshengzhanghao` (`xueshengzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1746517617883 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuesheng`
--

LOCK TABLES `xuesheng` WRITE;
/*!40000 ALTER TABLE `xuesheng` DISABLE KEYS */;
INSERT INTO `xuesheng` VALUES (41,'2025-05-06 07:36:20','学生账号1','123456','学生姓名1','file/xueshengTouxiang1.jpg','男','19819881111','专业1','班级1'),(42,'2025-05-06 07:36:20','学生账号2','123456','学生姓名2','file/xueshengTouxiang2.jpg','男','19819881112','专业2','班级2'),(43,'2025-05-06 07:36:20','学生账号3','123456','学生姓名3','file/xueshengTouxiang3.jpg','男','19819881113','专业3','班级3'),(44,'2025-05-06 07:36:20','学生账号4','123456','学生姓名4','file/xueshengTouxiang4.jpg','男','19819881114','专业4','班级4'),(45,'2025-05-06 07:36:20','学生账号5','123456','学生姓名5','file/xueshengTouxiang5.jpg','男','19819881115','专业5','班级5'),(46,'2025-05-06 07:36:20','学生账号6','123456','学生姓名6','file/xueshengTouxiang6.jpg','男','19819881116','专业6','班级6'),(47,'2025-05-06 07:36:20','学生账号7','123456','学生姓名7','file/xueshengTouxiang7.jpg','男','19819881117','专业7','班级7'),(48,'2025-05-06 07:36:20','学生账号8','123456','学生姓名8','file/xueshengTouxiang8.jpg','男','19819881118','专业8','班级8'),(49,'2025-05-06 07:36:20','学生账号9','123456','学生姓名9','file/xueshengTouxiang9.jpg','男','19819881119','专业9','班级9'),(50,'2025-05-06 07:36:20','学生账号10','123456','学生姓名10','file/xueshengTouxiang10.jpg','男','198198811110','专业10','班级10'),(1746517617882,'2025-05-06 07:46:57','111','111','小平安','file/1746517605399.png','男','13755555555','专业8','班级5');
/*!40000 ALTER TABLE `xuesheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xueshengchengji`
--

DROP TABLE IF EXISTS `xueshengchengji`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xueshengchengji` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jingsaimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '竞赛名称',
  `chengji` double NOT NULL COMMENT '成绩',
  `xueshengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生账号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `zhengmingcailiao` longtext COLLATE utf8mb4_unicode_ci COMMENT '证明材料',
  `suohuodejiangxiang` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所获得奖项',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生成绩';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xueshengchengji`
--

LOCK TABLES `xueshengchengji` WRITE;
/*!40000 ALTER TABLE `xueshengchengji` DISABLE KEYS */;
INSERT INTO `xueshengchengji` VALUES (1,'2025-05-06 07:36:20','竞赛名称1',1,'学生账号1','学生姓名1','班级1','专业1','','所获得奖项1','是',''),(2,'2025-05-06 07:36:20','竞赛名称2',2,'学生账号2','学生姓名2','班级2','专业2','','所获得奖项2','是',''),(3,'2025-05-06 07:36:20','竞赛名称3',3,'学生账号3','学生姓名3','班级3','专业3','','所获得奖项3','是',''),(4,'2025-05-06 07:36:20','竞赛名称4',4,'学生账号4','学生姓名4','班级4','专业4','','所获得奖项4','是',''),(5,'2025-05-06 07:36:20','竞赛名称5',5,'学生账号5','学生姓名5','班级5','专业5','','所获得奖项5','是',''),(6,'2025-05-06 07:36:20','竞赛名称6',6,'学生账号6','学生姓名6','班级6','专业6','','所获得奖项6','是',''),(7,'2025-05-06 07:36:20','竞赛名称7',7,'学生账号7','学生姓名7','班级7','专业7','','所获得奖项7','是',''),(8,'2025-05-06 07:36:21','竞赛名称8',8,'学生账号8','学生姓名8','班级8','专业8','','所获得奖项8','是',''),(9,'2025-05-06 07:36:21','竞赛名称9',9,'学生账号9','学生姓名9','班级9','专业9','','所获得奖项9','是',''),(10,'2025-05-06 07:36:21','竞赛名称10',10,'学生账号10','学生姓名10','班级10','专业10','','所获得奖项10','是','');
/*!40000 ALTER TABLE `xueshengchengji` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xueshengxuefen`
--

DROP TABLE IF EXISTS `xueshengxuefen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xueshengxuefen` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jingsaimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '竞赛名称',
  `xuefenleixing` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学分类型',
  `xuefen` double DEFAULT NULL COMMENT '学分',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  `xueshengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生账号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `fujian` longtext COLLATE utf8mb4_unicode_ci COMMENT '附件',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生学分';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xueshengxuefen`
--

LOCK TABLES `xueshengxuefen` WRITE;
/*!40000 ALTER TABLE `xueshengxuefen` DISABLE KEYS */;
INSERT INTO `xueshengxuefen` VALUES (1,'2025-05-06 07:36:21','竞赛名称1','学分类型1',1,'专业1','班级1','学生账号1','学生姓名1','','是',''),(2,'2025-05-06 07:36:21','竞赛名称2','学分类型2',2,'专业2','班级2','学生账号2','学生姓名2','','是',''),(3,'2025-05-06 07:36:21','竞赛名称3','学分类型3',3,'专业3','班级3','学生账号3','学生姓名3','','是',''),(4,'2025-05-06 07:36:21','竞赛名称4','学分类型4',4,'专业4','班级4','学生账号4','学生姓名4','','是',''),(5,'2025-05-06 07:36:21','竞赛名称5','学分类型5',5,'专业5','班级5','学生账号5','学生姓名5','','是',''),(6,'2025-05-06 07:36:21','竞赛名称6','学分类型6',6,'专业6','班级6','学生账号6','学生姓名6','','是',''),(7,'2025-05-06 07:36:21','竞赛名称7','学分类型7',7,'专业7','班级7','学生账号7','学生姓名7','','是',''),(8,'2025-05-06 07:36:21','竞赛名称8','学分类型8',8,'专业8','班级8','学生账号8','学生姓名8','','是',''),(9,'2025-05-06 07:36:21','竞赛名称9','学分类型9',9,'专业9','班级9','学生账号9','学生姓名9','','是',''),(10,'2025-05-06 07:36:21','竞赛名称10','学分类型10',10,'专业10','班级10','学生账号10','学生姓名10','','是','');
/*!40000 ALTER TABLE `xueshengxuefen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhuanye`
--

DROP TABLE IF EXISTS `zhuanye`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhuanye` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhuanye` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhuanye` (`zhuanye`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='专业';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhuanye`
--

LOCK TABLES `zhuanye` WRITE;
/*!40000 ALTER TABLE `zhuanye` DISABLE KEYS */;
INSERT INTO `zhuanye` VALUES (1,'2025-05-06 07:36:21','专业1'),(2,'2025-05-06 07:36:21','专业2'),(3,'2025-05-06 07:36:21','专业3'),(4,'2025-05-06 07:36:21','专业4'),(5,'2025-05-06 07:36:21','专业5'),(6,'2025-05-06 07:36:21','专业6'),(7,'2025-05-06 07:36:21','专业7'),(8,'2025-05-06 07:36:21','专业8'),(9,'2025-05-06 07:36:21','专业9'),(10,'2025-05-06 07:36:21','专业10'),(11,'2025-05-06 07:47:41','111');
/*!40000 ALTER TABLE `zhuanye` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-24 13:45:31
