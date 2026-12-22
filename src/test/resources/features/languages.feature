Feature: Language check (temporary)

  Scenario: Java and Groovy steps run
    Given the Java step runs
    And the Groovy step runs
    When I call GET /health
    Then the response status is 200

  Scenario: A failing scenario
    When I call GET /health
    Then the response status is 500

  Scenario: An undefined step
    Given a step nobody wrote
