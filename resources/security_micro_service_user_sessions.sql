-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: security_micro_service
-- ------------------------------------------------------
-- Server version	8.0.42

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `user_sessions`
--

DROP TABLE IF EXISTS `user_sessions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_sessions` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `revoked` tinyint(1) NOT NULL,
  `expires_at` timestamp NOT NULL,
  `client_address` varchar(255) NOT NULL,
  `version` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `iduser_sessions_UNIQUE` (`id`),
  KEY `user_id_fk_session_idx` (`user_id`),
  CONSTRAINT `user_id_fk_session` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_sessions`
--

LOCK TABLES `user_sessions` WRITE;
/*!40000 ALTER TABLE `user_sessions` DISABLE KEYS */;
INSERT INTO `user_sessions` VALUES ('40a40a4b-5952-46f0-b2aa-be7c9cd8c257','ed1f82e4-d3df-4090-b903-b6f9f6a6d088',0,'2026-10-05 12:52:32','127.0.0.1',0),('557a13a1-9793-4887-8e42-97d7fab14bb0','a40f29d2-115f-41bc-8ff6-e9738636e7de',0,'2026-10-07 14:20:38','127.0.0.1',0),('566861d6-655a-4055-a212-1799931cf089','a40f29d2-115f-41bc-8ff6-e9738636e7de',0,'2026-10-05 12:34:21','127.0.0.1',0),('997c6c41-859e-4879-8894-8ad3369a486e','a40f29d2-115f-41bc-8ff6-e9738636e7de',0,'2026-10-07 15:30:30','127.0.0.1',0),('9d40ea2e-143b-4c52-ac87-5cf9ec6e59ff','a40f29d2-115f-41bc-8ff6-e9738636e7de',0,'2026-10-07 14:14:17','127.0.0.1',0),('ee2dec6a-7235-4d2e-9a87-5409d977b4b1','a40f29d2-115f-41bc-8ff6-e9738636e7de',0,'2026-10-05 12:36:43','127.0.0.1',0);
/*!40000 ALTER TABLE `user_sessions` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-10-08 15:34:01
