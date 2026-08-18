## 🛠️ Solução de Problemas & Notas de Versão (Troubleshooting)

### H2 Console com Spring Boot 4.x
* **Problema:** Erro `HTTP 404 - No static resource h2-console` ao tentar acessar `/h2-console`, mesmo com as propriedades `spring.h2.console.enabled=true` configuradas no `application.properties`.
* **Causa:** No Spring Boot 4.x, o console web do H2 foi desmembrado da dependência principal do H2 e isolado em um starter próprio (`spring-boot-h2console`).
* **Solução:** Adicionar explicitamente o starter do console H2 no `pom.xml`:
  ```xml
  <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-h2console</artifactId>
  </dependency>