CREATE TABLE cidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL
);

CREATE TABLE historico_clima (
    id INT AUTO_INCREMENT PRIMARY KEY,
    temperatura DECIMAL NOT NULL,
    umidade INT NOT NULL,
    descricao_clima VARCHAR(255),
    data_consulta DATETIME NOT NULL,
    cidade_id INT,
    FOREIGN KEY (cidade_id) REFERENCES cidades(id)
);

