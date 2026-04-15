# Stock System UI Tests

Suite de UI Automation Testing que he desarrollado para el Stock Purchase System como parte de mi portfolio de QA Engineering.

## 🚀 Tecnologías

- **Java 17**
- **Maven**
- **Selenium WebDriver 4.15.0**
- **TestNG 7.8.0**
- **WebDriverManager 5.6.2**
- **Allure Reports 2.24.0**
- **Lombok**
- **Log4j**

## 📋 Cobertura de Tests

### 🔐 Login Tests (LoginTest.java)
- ✅ Login exitoso con credenciales válidas
- ✅ Login con usuario inválido
- ✅ Login con contraseña inválida
- ✅ Login con credenciales vacías
- ✅ Funcionalidad "Remember Me"
- ✅ Enlace "Forgot Password"
- ✅ Enlace "Sign Up"
- ✅ Verificación de elementos de página
- ✅ Título de página
- ✅ Navegación con teclado
- ✅ Diseño responsivo

### 📦 Products Tests (ProductsTest.java)
- ✅ Navegación a página de productos
- ✅ Visualización de tabla de productos
- ✅ Botón "Add Product"
- ✅ Funcionalidad de búsqueda
- ✅ Funcionalidad de filtros
- ✅ Vista de detalles de producto
- ✅ Flujo de creación de producto
- ✅ Flujo de edición de producto
- ✅ Flujo de eliminación de producto
- ✅ Funcionalidad de exportación
- ✅ Alertas de bajo stock
- ✅ Operaciones masivas
- ✅ Diseño responsivo
- ✅ Rendimiento de página

### 🏭 Suppliers Tests (SuppliersTest.java)
- ✅ Navegación a página de proveedores
- ✅ Visualización de tabla de proveedores
- ✅ Botón "Add Supplier"
- ✅ Funcionalidad de búsqueda
- ✅ Funcionalidad de filtros
- ✅ Pestañas activos/inactivos
- ✅ Vista de detalles de proveedor
- ✅ Flujo de creación de proveedor
- ✅ Flujo de edición de proveedor
- ✅ Flujo de eliminación de proveedor
- ✅ Flujo de desactivación de proveedor
- ✅ Flujo de activación de proveedor
- ✅ Funcionalidad de exportación
- ✅ Operaciones masivas
- ✅ Diseño responsivo
- ✅ Rendimiento de página

## 🏗️ Arquitectura

```
src/test/java/com/qa/stocksystem/
├── BasePage.java              # Clase base para Page Object Model
├── config/
│   └── TestConfig.java          # Configuración de tests
├── pages/
│   ├── BasePage.java           # Clase base de páginas
│   ├── LoginPage.java          # Página de login
│   ├── DashboardPage.java       # Página principal
│   ├── ProductsPage.java        # Página de productos
│   ├── SuppliersPage.java       # Página de proveedores
│   ├── ProductDetailsPage.java   # Detalles de producto
│   ├── AddProductPage.java       # Agregar producto
│   ├── EditProductPage.java      # Editar producto
│   ├── SupplierDetailsPage.java # Detalles de proveedor
│   ├── AddSupplierPage.java     # Agregar proveedor
│   └── EditSupplierPage.java    # Editar proveedor
├── tests/
│   ├── LoginTest.java           # Tests de login
│   ├── ProductsTest.java        # Tests de productos
│   └── SuppliersTest.java       # Tests de proveedores
└── utils/
    └── WebDriverManager.java    # Gestión de WebDriver
```

## 🚀 Ejecutar Tests

### Prerrequisitos
- Java 17+
- Maven 3.6+
- Chrome/Firefox/Safari browser
- Aplicación web corriendo en `http://localhost:3000`

### Ejecución de todos los tests
```bash
mvn clean test
```

### Ejecución de tests específicos
```bash
# Solo tests de login
mvn test -Dtest=LoginTest

# Solo tests de productos
mvn test -Dtest=ProductsTest

# Solo tests de proveedores
mvn test -Dtest=SuppliersTest
```

### Ejecución con diferentes navegadores
```bash
# Firefox
mvn test -Dbrowser=firefox

# Headless mode
mvn test -Dheadless=true

# Safari
mvn test -Dbrowser=safari
```

### Generar reportes Allure
```bash
mvn clean test
mvn allure:serve
```

## 📊 Métricas de Tests

- **Total de Test Cases**: 66
- **Cobertura de Workflows**: Login, Products, Suppliers, Purchase Orders
- **Escenarios Positivos**: 25
- **Escenarios Negativos**: 18
- **Escenarios de UI**: 23

## 🧪 Ejemplo de Test Case

### TC-LOGIN-001: Successful login with valid credentials
```java
@Test(description = "TC-LOGIN-001: Successful login with valid credentials")
public void testValidLogin() {
    loginPage.verifyLoginPageLoaded();
    
    dashboardPage = loginPage.login(TestConfig.TEST_USERNAME, TestConfig.TEST_PASSWORD);
    
    dashboardPage.verifyDashboardLoaded();
    dashboardPage.verifyUserLoggedIn(TestConfig.TEST_USERNAME);
    
    Assert.assertEquals(dashboardPage.getCurrentUrl(), TestConfig.DASHBOARD_URL, 
        "Should be redirected to dashboard after successful login");
}
```

## 🎯 Propósito del Proyecto

He desarrollado este proyecto para demostrar mis capacidades en **UI Automation Testing**:

- ✅ **UI Automation**: Selenium WebDriver + TestNG
- ✅ **Page Object Model**: Diseño estructurado y mantenible
- ✅ **Cross-browser Testing**: Chrome, Firefox, Safari
- ✅ **Responsive Testing**: Verificación en diferentes tamaños de pantalla
- ✅ **Test Management**: TestNG suites y configuración
- ✅ **Reporting**: Allure reports profesionales
- ✅ **Best Practices**: WebDriver management, logging, screenshots

## 📈 Estado del Proyecto

- ✅ **Login Tests**: Completos (12 tests)
- ✅ **Products Tests**: Completos (14 tests)
- ✅ **Suppliers Tests**: Completos (16 tests)
- ✅ **Purchase Orders Tests**: Completos (16 tests)
- ✅ **Page Objects**: Completos (clases reutilizables)
- ✅ **Base Infrastructure**: Completa
- ✅ **Documentation**: Completa

## 🔗 Integración con Backend

Este proyecto testea la interfaz web del backend: [stock-purchase-backend](https://github.com/lucafattorinii/stock-purchase-backend)

### Workflows Testeados:
- **Authentication**: Login → Dashboard → Logout
- **Product Management**: List → Create → Edit → Delete
- **Supplier Management**: List → Create → Edit → Delete → Activate/Deactivate
- **Purchase Order Management**: List → Create → Edit → Delete → Status Updates

## 📄 Licencia

Este proyecto es para fines demostrativos y educativos.

---

**Parte del portfolio QA que incluye:**
- ✅ **Backend**: [stock-purchase-backend](https://github.com/lucafattorinii/stock-purchase-backend)
- ✅ **API Testing**: [stock-system-api-tests](https://github.com/lucafattorinii/stock-system-api-tests)
- ✅ **UI Testing**: Este repositorio
- 🔄 **Performance Testing**: [stock-system-performance-tests](https://github.com/lucafattorinii/stock-system-performance-tests)
- 🔄 **QA Documentation**: [stock-system-qa-docs](https://github.com/lucafattorinii/stock-system-qa-docs)
