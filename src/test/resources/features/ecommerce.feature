Feature: E-commerce Demoblaze

  Scenario Outline: Adicionar produto ao carrinho
    Given que estou na página inicial
    When seleciono o produto "<produto>"
    And adiciono ao carrinho
    Then o produto "<produto>" deve aparecer no carrinho

    Examples:
      | produto              |
      | Samsung galaxy s6    |
      | Nokia lumia 1520     |

  Scenario Outline: Validar preço do produto no carrinho
    Given que estou na página do produto "<produto>"
    When adiciono o produto ao carrinho
    Then o preço do produto no carrinho deve ser igual ao preço exibido na página do produto

    Examples:
      | produto              |
      | Samsung galaxy s6    |
      | Nokia lumia 1520     |

  Scenario Outline: Navegar por categoria e selecionar produto
    Given que estou na página inicial
    When seleciono a categoria "<categoria>"
    And seleciono o produto "<produto>"
    Then o produto exibido deve ser "<produto>"

    Examples:
      | categoria | produto           |
      | Phones    | Samsung galaxy s6 |
      | Laptops   | Sony vaio i5      |