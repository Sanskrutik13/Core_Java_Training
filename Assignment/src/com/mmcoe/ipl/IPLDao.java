package com.mmcoe.ipl;

import java.util.List;

public interface IPLDao {

    void addTeam(String team, List<String> players);

    List<String> findTeam(String team);

    void displayAll();
}