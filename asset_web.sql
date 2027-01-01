-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- 主機： localhost:8889
-- 產生時間： 2027 年 01 月 01 日 12:18
-- 伺服器版本： 8.0.46
-- PHP 版本： 8.3.36

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- 資料庫： `asset_web`
--

-- --------------------------------------------------------

--
-- 資料表結構 `assets`
--

CREATE TABLE `assets` (
  `id` bigint NOT NULL COMMENT '編號',
  `members_id` bigint NOT NULL COMMENT '會員編號',
  `category` varchar(20) NOT NULL COMMENT '資產類別：不動產、動產',
  `name` varchar(100) NOT NULL COMMENT '名稱',
  `amount` decimal(20,2) NOT NULL COMMENT '金額'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='資產';

-- --------------------------------------------------------

--
-- 資料表結構 `cash`
--

CREATE TABLE `cash` (
  `members_id` bigint NOT NULL COMMENT '會員編號',
  `twd` decimal(20,2) NOT NULL DEFAULT '0.00' COMMENT '台幣',
  `usd` decimal(20,2) NOT NULL DEFAULT '0.00' COMMENT '美金'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='現金';

-- --------------------------------------------------------

--
-- 資料表結構 `debt`
--

CREATE TABLE `debt` (
  `id` bigint NOT NULL COMMENT '編號',
  `members_id` bigint NOT NULL COMMENT '會員編號',
  `name` varchar(100) NOT NULL COMMENT '名稱',
  `amount` decimal(20,2) NOT NULL COMMENT '金額'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='負債';

-- --------------------------------------------------------

--
-- 資料表結構 `members`
--

CREATE TABLE `members` (
  `id` bigint NOT NULL COMMENT '會員編號',
  `user_name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '會員姓名',
  `phone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '電話',
  `email` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'Email',
  `address` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `account` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '帳號',
  `user_password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密碼'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- 資料表結構 `stocks`
--

CREATE TABLE `stocks` (
  `id` bigint NOT NULL COMMENT '編號',
  `members_id` bigint NOT NULL COMMENT '會員編號',
  `market` varchar(2) NOT NULL COMMENT '市場：TW、US',
  `name` varchar(20) NOT NULL COMMENT '股票代號',
  `shares` decimal(20,6) NOT NULL COMMENT '持股數量'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='股票持股';

--
-- 已傾印資料表的索引
--

--
-- 資料表索引 `assets`
--
ALTER TABLE `assets`
  ADD PRIMARY KEY (`id`),
  ADD KEY `members_id` (`members_id`);

--
-- 資料表索引 `cash`
--
ALTER TABLE `cash`
  ADD PRIMARY KEY (`members_id`);

--
-- 資料表索引 `debt`
--
ALTER TABLE `debt`
  ADD PRIMARY KEY (`id`),
  ADD KEY `members_id` (`members_id`);

--
-- 資料表索引 `members`
--
ALTER TABLE `members`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD UNIQUE KEY `account` (`account`);

--
-- 資料表索引 `stocks`
--
ALTER TABLE `stocks`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `members_id` (`members_id`,`market`,`name`);

--
-- 在傾印的資料表使用自動遞增(AUTO_INCREMENT)
--

--
-- 使用資料表自動遞增(AUTO_INCREMENT) `assets`
--
ALTER TABLE `assets`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT COMMENT '編號';

--
-- 使用資料表自動遞增(AUTO_INCREMENT) `debt`
--
ALTER TABLE `debt`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT COMMENT '編號';

--
-- 使用資料表自動遞增(AUTO_INCREMENT) `members`
--
ALTER TABLE `members`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT COMMENT '會員編號';

--
-- 使用資料表自動遞增(AUTO_INCREMENT) `stocks`
--
ALTER TABLE `stocks`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT COMMENT '編號';

--
-- 已傾印資料表的限制式
--

--
-- 資料表的限制式 `assets`
--
ALTER TABLE `assets`
  ADD CONSTRAINT `assets_ibfk_1` FOREIGN KEY (`members_id`) REFERENCES `members` (`id`);

--
-- 資料表的限制式 `cash`
--
ALTER TABLE `cash`
  ADD CONSTRAINT `cash_ibfk_1` FOREIGN KEY (`members_id`) REFERENCES `members` (`id`);

--
-- 資料表的限制式 `debt`
--
ALTER TABLE `debt`
  ADD CONSTRAINT `debt_ibfk_1` FOREIGN KEY (`members_id`) REFERENCES `members` (`id`);

--
-- 資料表的限制式 `stocks`
--
ALTER TABLE `stocks`
  ADD CONSTRAINT `stocks_ibfk_1` FOREIGN KEY (`members_id`) REFERENCES `members` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
