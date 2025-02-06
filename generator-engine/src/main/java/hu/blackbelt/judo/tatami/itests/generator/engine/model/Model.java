package hu.blackbelt.judo.tatami.jsl.itests.generator.engine.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Model {
    String name;
    List<Actor> actors;
    Boolean playwrightTest;
    Boolean skipGitIgnore;
}
