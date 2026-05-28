Sistema de Gestión de Inventario para Despensa y Menú de Restaurante
Este proyecto consiste en un sistema de gestión web desarrollado con Spring Boot en el backend y una interfaz web basada en estándares de desarrollo del lado del cliente. La aplicación está diseñada bajo el marco de la materia Programación Orientada a Objetos (POO) e implementa patrones de diseño de software para garantizar la mantenibilidad y modularidad del código.

Propósito del Proyecto
El proyecto consiste en una plataforma de gestión integral para establecimientos gastronómicos. Su propósito fundamental es unificar bajo un mismo modelo de datos el control físico de inventario (insumos y materias primas), la planificación técnica de cocina (recetas) y el ciclo operativo de ventas y atención al público (menús y pedidos de clientes).

Dominio de Negocio y Estructura Conceptual
El sistema modela las interacciones de un restaurante a través de cinco áreas operativas interconectadas:

1. Gestión de Inventario y Abastecimiento (La Despensa)
Representa el almacén centralizado del restaurante. Controla el stock físico en kilogramos o unidades de cada uno de los Ingredientes.
Este módulo está directamente asociado a un control de auditoría histórica automatizada para registrar correcciones de existencias e identificar pérdidas.

2. Jerarquía de Roles y Actores (Personal y Clientes)
Aplica el principio de herencia en base de datos para modelar a todos los individuos a partir de una clase común Persona (cédula, nombre, datos de contacto y credenciales de acceso).
Se especializa en actores específicos de la organización:
Gerente: Responsable de la administración del personal, supervisión de la despensa y diseño global del menú.
Chef: Responsable técnico de la cocina, encargado de formular las preparaciones y recetas.
Mesero: Intermediario operativo responsable de registrar la atención y despachar los pedidos en salón.
Cliente: Beneficiario final de los servicios, asociado a las órdenes de consumo.

3. Planificación Gastronómica (Recetas)
Modelado de las preparaciones técnicas (Receta) elaboradas por el Chef.
Cada receta establece una relación de muchos a muchos con los Ingredientes necesarios para su preparación, definiendo la estructura técnica que valida los requerimientos de insumos en cocina.

4. Estructura del Menú Comercial
Modelado de la oferta comercial del restaurante mediante la entidad Menu, administrada por el Gerente.
Implementa una jerarquía de herencia para catalogar de forma diferenciada los distintos tipos de Alimentos:
Platos Fuertes: El núcleo alimenticio de la carta.
Postres: Elementos de repostería.
Bebidas: Oferta de tragos y líquidos.
Adicionales: Acompañamientos y extras solicitados por el cliente.

5. Flujo Operativo de Ventas (Pedidos)
Ciclo de vida de una orden (Pedido) desde su captura en salón por el Mesero para un Cliente específico.
Calcula de manera dinámica el costo total consolidado de los Alimentos seleccionados y mantiene la trazabilidad del estado del servicio (activo/inactivo).
Objetivos a Lograr con el Sistema
Trazabilidad Operativa e Integridad: Lograr un control absoluto del flujo de insumos. El sistema persigue que ninguna receta o plato pueda confeccionarse sin un registro estricto del consumo de materias primas de la despensa, previniendo descuadres de stock.
Auditoría y Transparencia Administrativa: Implementar un registro histórico indeleble de cada cambio en los datos sensibles (tales como variaciones de inventario o modificaciones de personal), asegurando que el administrador pueda auditar cada estado previo del sistema.
Modularidad y Escalabilidad del Software: Demostrar la viabilidad práctica de los patrones de diseño orientados a objetos (abstracción, encapsulamiento, polimorfismo y herencia). El software busca ser una base modular que permita añadir nuevos tipos de alimentos, roles de personal o reglas de facturación sin alterar la lógica de negocio central preexistente.
Consistencia de Datos en Entornos Distribuidos: Validar tanto en el cliente como en el servidor que no existan inconsistencias operativas (evitando stocks negativos, entradas numéricas erróneas o duplicidad de registros clave), garantizando la estabilidad de la plataforma bajo cargas concurrentes de uso.
<img width="1336" height="842" alt="Uml-Menu" src="https://github.com/user-attachments/assets/82498a19-fa0e-4550-9d3f-481e537fd65d" />

