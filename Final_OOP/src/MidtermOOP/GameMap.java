/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
import java.util.ArrayList;

public class GameMap
{
    private String Name;
    private String MapType;
    private String Difficulty;
    private Entity[][] Grid;
    private ArrayList<Entity> Entities;

    public GameMap(String nameVal, String mapTypeVal, String difficultyVal,
                   int width, int height)
    {
        Name = nameVal;
        MapType = mapTypeVal;
        Difficulty = difficultyVal;
        Grid = new Entity[width][height];
        Entities = new ArrayList<Entity>();
    }

    public String getName()
    {
        return Name;
    }

    public String getMapType()
    {
        return MapType;
    }

    public String getDifficulty()
    {
        return Difficulty;
    }

    public boolean IsFree(int X, int Y)
    {
        if (X < 0 || X >= Grid.length || Y < 0 || Y >= Grid[0].length)
        {
            return false;
        }
        return Grid[X][Y] == null;
    }

    public boolean Place(Entity e)
    {
        if (IsFree(e.X, e.Y))
        {
            Grid[e.X][e.Y] = e;
            Entities.add(e);
            return true;
        }
        return false;
    }

    public void RemoveEntity(Entity e)
    {
        if (Entities.remove(e))
        {
            Grid[e.X][e.Y] = null;
        }
    }

    public Entity GetEntityAt(int X, int Y)
    {
        if (X < 0 || X >= Grid.length || Y < 0 || Y >= Grid[0].length)
        {
            return null;
        }
        return Grid[X][Y];
    }

    public int CountEntities()
    {
        return Entities.size();
    }

    public String toString()
    {
        return "Map " + Name + ", Type " + MapType + ", Difficulty " + Difficulty
               + ", Entities " + Entities.size();
    }

    public boolean equals(Object o)
    {
        GameMap m = (GameMap) o;
        return Name.equals(m.Name) && MapType.equals(m.MapType)
               && Difficulty.equals(m.Difficulty);
    }
}