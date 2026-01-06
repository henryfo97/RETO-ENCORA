Feature: Inicio de sesión en Parabank

  Background:
    Given se ingresa a la página de registro de Parabank

  @Registro
  Scenario Outline: Crear cuentas e iniciar sesión con diferentes usuarios
    When se ingresa el primer nombre "<firstname>"
    And se ingresa el apellido "<lastname>"
    And se ingresa la direccion "<address>"
    And se ingresa la ciudad "<city>"
    And se ingresa el estado de la ciudad "<state>"
    And se ingresa el zip code "<zipcode>"
    And se ingresa el telefono "<phone>"
    And se ingresa el ssn "<ssn>"
    And se ingresa el username "<username>"
    And se ingresa la clave "<password>"
    And se ingresa la clave por segunda vez "<confirmpass>"
    And se da click en el boton de registro
    And se valida que se haya creado la cuenta correctamente
    And se da click en logout para volver a iniciar sesion
    And se vuelve a loguear con usuario "<username>" y "<password>"
    Then el inicio de sesión debe ser exitoso

    Examples:
      | firstname | lastname | address           | city       | state       | zipcode | phone     | ssn  | username    | password   | confirmpass |
      | Juan      | Perez    | Av. Larco 123     | Lima       | Lima        | 15074   | 999000111 | 1001 | juanp123    | clave123   | clave123    |
      | Maria     | Lopez    | Calle Real 456    | Huancayo   | Junin       | 12001   | 988777666 | 1002 | marial456   | pass2024   | pass2024    |
      | Pedro     | Ruiz     | Jr. Union 789     | Cusco      | Cusco       | 08002   | 977666555 | 1003 | pedrorui    | secure1    | secure1     |
      | Ana       | Torres   | Av. Ejercito 101  | Arequipa   | Arequipa    | 04001   | 966555444 | 1004 | anatorres   | arequipa1  | arequipa1   |
      | Luis      | Quispe   | Calle Nueva 22    | Ayacucho   | Ayacucho    | 05001   | 955444333 | 1005 | luisq88     | testpass   | testpass    |
      | Sofia     | Mendoza  | Av. Grau 555      | Piura      | Piura       | 20001   | 944333222 | 1006 | sofiam55    | piurana    | piurana     |
      | Jorge     | Flores   | Jr. Pizarro 33    | Trujillo   | La Libertad | 13001   | 933222111 | 1007 | jorgef33    | trujillo   | trujillo    |
      | Elena     | Castro   | Av. Balta 900     | Chiclayo   | Lambayeque  | 14001   | 922111000 | 1008 | elenac90    | norte123   | norte123    |
      | Miguel    | Silva    | Calle Arica 77    | Tacna      | Tacna       | 23001   | 911000999 | 1009 | miguels77   | tacna2026  | tacna2026   |
      | Lucia     | Ramos    | Av. Sol 444       | Puno       | Puno        | 21001   | 900999888 | 1010 | luciar44    | titicaca   | titicaca    |
      | David     | Vargas   | Jr. Callao 12     | Ica        | Ica         | 11001   | 987123456 | 1011 | davidv12    | ica456     | ica456      |
      | Carmen    | Rios     | Calle 2 de Mayo   | Juliaca    | Puno        | 21101   | 976234567 | 1012 | carmenr22   | julia123   | julia123    |
      | Victor    | Huaman   | Av. Brasil 2020   | Lima       | Lima        | 15001   | 965345678 | 1013 | victorh20   | lima2026   | lima2026    |
      | Rosa      | Chavez   | Jr. Bolivar 88    | Cajamarca  | Cajamarca   | 06001   | 954456789 | 1014 | rosach88    | caja123    | caja123     |
      | Manuel    | Salas    | Calle 7 404       | Iquitos    | Loreto      | 16001   | 943567890 | 1015 | manuels40   | selva123   | selva123    |
      | Diana     | Leon     | Av. Marina 500    | Callao     | Callao      | 07001   | 932678901 | 1016 | dianal50    | puerto1    | puerto1     |
      | Fernando  | Aguilar  | Jr. Moquegua 5    | Moquegua   | Moquegua    | 18001   | 921789012 | 1017 | feragui5    | moque123   | moque123    |
      | Andrea    | Castillo | Calle Lima 10     | Huacho     | Lima        | 15131   | 910890123 | 1018 | andreac10   | nortechi   | nortechi    |
      | Roberto   | Cruz     | Av. Tumbes 99     | Tumbes     | Tumbes      | 24001   | 998901234 | 1019 | robertoc9   | frontera   | frontera    |
      | Patricia  | Vega     | Jr. Amazonas 1    | Chachapoyas| Amazonas    | 01001   | 987012345 | 1020 | patriv01    | amazonas   | amazonas    |
