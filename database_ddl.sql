-- 図書館システム DDL
-- Database: 図書館システム

CREATE DATABASE IF NOT EXISTS `図書館システム` CHARACTER SET utf8mb4;
USE `図書館システム`;

-- ユーザーマスタ
CREATE TABLE IF NOT EXISTS `ユーザーマスタ` (
    `ユーザーID` INT AUTO_INCREMENT PRIMARY KEY,
    `ユーザー名` VARCHAR(50) NOT NULL,
    `パスワード` VARCHAR(255) NOT NULL,
    `ユーザー権限フラグ` TINYINT(1) NOT NULL
);

-- 図書管理
CREATE TABLE IF NOT EXISTS `図書管理` (
    `図書ID` INT AUTO_INCREMENT PRIMARY KEY,
    `図書名` VARCHAR(100) NOT NULL,
    `作家名` VARCHAR(50) NOT NULL,
    `出版年月日` DATE NOT NULL,
    `貸出フラグ` TINYINT(1) NOT NULL DEFAULT 0,
    `貸出ユーザーID` INT NULL,
    FOREIGN KEY (`貸出ユーザーID`) REFERENCES `ユーザーマスタ`(`ユーザーID`)
);

-- サンプルデータ: 管理者
INSERT INTO `ユーザーマスタ` (`ユーザー名`, `パスワード`, `ユーザー権限フラグ`) VALUES
('admin01', 'admin123', 0);

-- サンプルデータ: 一般ユーザー
INSERT INTO `ユーザーマスタ` (`ユーザー名`, `パスワード`, `ユーザー権限フラグ`) VALUES
('yamada', 'user123', 1),
('tanaka', 'user456', 1);

-- サンプルデータ: 図書
INSERT INTO `図書管理` (`図書名`, `作家名`, `出版年月日`, `貸出フラグ`, `貸出ユーザーID`) VALUES
('リーダブルコード', 'Dustin Boswell', '2012-06-23', 0, NULL),
('Java言語で学ぶデザインパターン入門', '結城浩', '2004-06-01', 0, NULL),
('SQLアンチパターン', 'Bill Karwin', '2013-01-25', 0, NULL);
