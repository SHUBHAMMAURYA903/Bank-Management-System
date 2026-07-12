-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: bankmanagementsystem
-- ------------------------------------------------------
-- Server version	8.0.45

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
-- Table structure for table `bank`
--

DROP TABLE IF EXISTS `bank`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bank` (
  `pin` varchar(10) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  `amount` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bank`
--

LOCK TABLES `bank` WRITE;
/*!40000 ALTER TABLE `bank` DISABLE KEYS */;
INSERT INTO `bank` VALUES ('4040','Mon Jun 29 13:48:48 IST 2026','Deposit','10000'),('4040','Mon Jun 29 14:24:28 IST 2026','Withdrawal','1000'),('4040','Mon Jun 29 16:31:18 IST 2026','Withdrawl','2000'),('4040','Wed Jul 01 00:10:09 IST 2026','Deposit','3000'),('4040','Wed Jul 01 00:10:30 IST 2026','Deposit','1000'),('4040','Wed Jul 01 00:10:49 IST 2026','Withdrawal','2000'),('4040','Wed Jul 01 00:11:02 IST 2026','Withdrawl','1000'),('4040','Wed Jul 01 01:10:17 IST 2026','Deposit','1000s'),('1010','Sun Jul 12 18:28:32 IST 2026','Deposit','10000'),('1010','Sun Jul 12 18:29:29 IST 2026','Withdrawal','50000'),('1010','Sun Jul 12 18:30:41 IST 2026','Deposit','50000'),('','Sun Jul 12 18:37:25 IST 2026','Deposit','500'),('','Sun Jul 12 18:37:46 IST 2026','Withdrawal','500'),('1010','Sun Jul 12 18:39:55 IST 2026','Withdrawal','1000');
/*!40000 ALTER TABLE `bank` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login` (
  `formno` varchar(20) DEFAULT NULL,
  `cardnumber` varchar(25) DEFAULT NULL,
  `pin` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login`
--

LOCK TABLES `login` WRITE;
/*!40000 ALTER TABLE `login` DISABLE KEYS */;
INSERT INTO `login` VALUES ('','50409541617028','4040'),('5656','50409570910511','1010');
/*!40000 ALTER TABLE `login` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signup`
--

DROP TABLE IF EXISTS `signup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signup` (
  `formno` varchar(20) DEFAULT NULL,
  `name` varchar(20) DEFAULT NULL,
  `father_name` varchar(20) DEFAULT NULL,
  `dob` varchar(20) DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `email` varchar(30) DEFAULT NULL,
  `marital_status` varchar(20) DEFAULT NULL,
  `address` varchar(40) DEFAULT NULL,
  `city` varchar(25) DEFAULT NULL,
  `state` varchar(25) DEFAULT NULL,
  `pin` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signup`
--

LOCK TABLES `signup` WRITE;
/*!40000 ALTER TABLE `signup` DISABLE KEYS */;
INSERT INTO `signup` VALUES ('8041','dhgrd','','','null','','null','','','',''),('4439','shubham','pramod','14 Jul 2004','male','fthrdf ','unmarried','dfghdf','azam','up','276001'),('5681','f','vf','4 Jun 2026','female','cf','unmarried','vc','vvb','bh','v'),('4179','fgb','','','null','','null','gv','','',''),('3107','shubham','prsnmik','3 Jun 2026','male','eger','unmarried','ukmu','yju65t','ergtergt','2342'),('3216','fghf','','','null','','null','','','',''),('8214','shubham maurya','pramod kumar','14 Jul 2004','male','shubhammaurya4032@gmail.com','unmarried','atlas tank','azamgarh','up','276001'),('9474','shubham maurya','pramod kumar maurya','14 Jul 2004','male','shubhammaurya4032@gmail.com','unmarried','atlas tank','azamgarh','up','276001'),('5656','yash verma','kamalkant verma','3 Jan 2005','male','yashverma321@gmail.com','unmarried','defence colony','lucknow','up','43534');
/*!40000 ALTER TABLE `signup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signupthree`
--

DROP TABLE IF EXISTS `signupthree`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signupthree` (
  `formno` varchar(20) DEFAULT NULL,
  `accountTye` varchar(40) DEFAULT NULL,
  `cardnumber` varchar(25) DEFAULT NULL,
  `pin` varchar(10) DEFAULT NULL,
  `facility` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signupthree`
--

LOCK TABLES `signupthree` WRITE;
/*!40000 ALTER TABLE `signupthree` DISABLE KEYS */;
INSERT INTO `signupthree` VALUES ('','Saving Account','3202458250409600000000','77281000','ATM CARD'),('','Saving Account','2095557950409600000000','23861000','ATM CARD'),('','Saving Account','3504277550409600000000','66631000','ATM CARD'),('','Saving Account','5903437450409600000000','5321000','ATM CARD'),('','Saving Account','50409613041406','4419','ATM CARD'),('','Saving Account','50409583604886','209','ATM CARD'),('','Saving Account','50409582539566','1876','ATM CARD'),('','Saving Account','50409519129724','5601','ATM CARD'),('','Saving Account','50409563768839','1582','ATM CARD'),('','Saving Account','50409660650910','3839','ATM CARD'),('','Saving Account','50409585702359','7118',''),('','Saving Account','50409607892158','854','ATM CARD'),('','Saving Account','50409684033872','4228','ATM CARD '),('','Saving Account','50409677958280','544','ATM CARD '),('','Saving Account','50409541617028','4040','ATM CARD '),('5656','Saving Account','50409570910511','1010','Mobile Banking ');
/*!40000 ALTER TABLE `signupthree` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signuptwo`
--

DROP TABLE IF EXISTS `signuptwo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signuptwo` (
  `formno` varchar(20) DEFAULT NULL,
  `religion` varchar(20) DEFAULT NULL,
  `category` varchar(20) DEFAULT NULL,
  `income` varchar(20) DEFAULT NULL,
  `education` varchar(20) DEFAULT NULL,
  `occupation` varchar(20) DEFAULT NULL,
  `pan` varchar(20) DEFAULT NULL,
  `aadhar` varchar(20) DEFAULT NULL,
  `seniorcitizen` varchar(20) DEFAULT NULL,
  `existingaccount` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signuptwo`
--

LOCK TABLES `signuptwo` WRITE;
/*!40000 ALTER TABLE `signuptwo` DISABLE KEYS */;
INSERT INTO `signuptwo` VALUES ('0','Hindu','general','Null','Non-graduation','Non-graduation','','','null','null'),('0','Hindu','obc','<1,50,000','Post-Graduate','Post-Graduate','233343','2e242','no','Yes'),('0','Hindu','general','Null','Non-graduation','Salaried','w4t23','sdfwges','no','no'),('0','Hindu','general','Null','Non-graduation','Salaried','','','null','null'),('0','Hindu','obc','Null','Post-Graduate','Student','pan3452','3434265893','no','no'),('0','Hindu','obc','Null','Post-Graduate','Student','pan1234','3434265893','no','no'),('5656','Hindu','obc','Null','Graduate','Student','hgv12342','3434266398','no','no');
/*!40000 ALTER TABLE `signuptwo` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-12 20:36:05
