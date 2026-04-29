package fr.epita.assistants.yakamon.presentation.api.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class StartRequest{
    public String mapPath;
    public String playerName;
}