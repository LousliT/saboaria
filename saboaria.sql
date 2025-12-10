-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema saboaria
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema saboaria
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `saboaria` DEFAULT CHARACTER SET utf8mb3 ;
USE `saboaria` ;

-- -----------------------------------------------------
-- Table `saboaria`.`fornecedor`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `saboaria`.`fornecedor` (
  `id_fornecedor` INT NOT NULL AUTO_INCREMENT,
  `nome_for` VARCHAR(45) NULL DEFAULT NULL,
  `cnpj_for` VARCHAR(45) NULL DEFAULT NULL,
  `telefone_for` VARCHAR(45) NULL DEFAULT NULL,
  `email_for` VARCHAR(45) NULL DEFAULT NULL,
  PRIMARY KEY (`id_fornecedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `saboaria`.`materia_prima`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `saboaria`.`materia_prima` (
  `id_materia_prima` INT NOT NULL AUTO_INCREMENT,
  `nome_mp` VARCHAR(100) NULL DEFAULT NULL,
  `descricao_mp` VARCHAR(200) NULL DEFAULT NULL,
  `un_medida_mp` FLOAT NULL DEFAULT NULL,
  `qtd_estoque_mp` INT NULL DEFAULT NULL,
  `custo_un_mp` FLOAT NULL DEFAULT NULL,
  `id_fornecedor` INT NOT NULL,
  PRIMARY KEY (`id_materia_prima`),
  INDEX `fk_materia_prima_fornecedor_idx` (`id_fornecedor` ASC) VISIBLE,
  CONSTRAINT `fk_materia_prima_fornecedor`
    FOREIGN KEY (`id_fornecedor`)
    REFERENCES `saboaria`.`fornecedor` (`id_fornecedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `saboaria`.`receita`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `saboaria`.`receita` (
  `id_receita` INT NOT NULL AUTO_INCREMENT,
  `rendimento_rec` INT NULL DEFAULT NULL,
  `previsao_fim_rec` DATE NULL DEFAULT NULL,
  PRIMARY KEY (`id_receita`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `saboaria`.`materia_prima_has_receita`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `saboaria`.`materia_prima_has_receita` (
  `id_materia_prima` INT NOT NULL,
  `id_receita` INT NOT NULL,
  `qtd_necessaria` DOUBLE NULL DEFAULT NULL,
  PRIMARY KEY (`id_materia_prima`, `id_receita`),
  INDEX `fk_materia_prima_has_receita_receita1_idx` (`id_receita` ASC) VISIBLE,
  INDEX `fk_materia_prima_has_receita_materia_prima1_idx` (`id_materia_prima` ASC) VISIBLE,
  CONSTRAINT `fk_materia_prima_has_receita_materia_prima1`
    FOREIGN KEY (`id_materia_prima`)
    REFERENCES `saboaria`.`materia_prima` (`id_materia_prima`),
  CONSTRAINT `fk_materia_prima_has_receita_receita1`
    FOREIGN KEY (`id_receita`)
    REFERENCES `saboaria`.`receita` (`id_receita`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `saboaria`.`produto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `saboaria`.`produto` (
  `id_produto` INT NOT NULL AUTO_INCREMENT,
  `nome_prd` VARCHAR(45) NULL DEFAULT NULL,
  `descricao_prd` TEXT NULL DEFAULT NULL,
  `preco_ven_prd` DOUBLE NULL DEFAULT NULL,
  `qtd_estoque_prd` INT NULL DEFAULT NULL,
  `id_receita` INT NOT NULL,
  PRIMARY KEY (`id_produto`),
  INDEX `fk_produto_receita1_idx` (`id_receita` ASC) VISIBLE,
  CONSTRAINT `fk_produto_receita1`
    FOREIGN KEY (`id_receita`)
    REFERENCES `saboaria`.`receita` (`id_receita`))
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb3;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
