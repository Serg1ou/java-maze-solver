package h06.problems;

import h06.world.DirectionVector;
import h06.world.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.awt.Point;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * An iterative implementation of a maze solver. The solver uses the left-hand rule to find a path from the start to
 * the end of the maze.
 *
 * @author Nhan Huynh
 */
@DoNotTouch
public class MazeSolverIterative implements MazeSolver {

    /**
     * Constructs an iterative maze solver.
     */
    @DoNotTouch
    public MazeSolverIterative() {
    }

    @StudentImplementationRequired
    @Override
    public DirectionVector nextStep(World world, Point p, DirectionVector d) {

        d=d.rotate90().rotate90();
        while (true){
            if (!world.isBlocked(p, d.rotate90())){
                return d.rotate90();
            }else  d=d.rotate90();

        }
    }

    @StudentImplementationRequired
    @Override
    public int numberOfSteps(World world, Point s, Point e, DirectionVector d) {
        int counter = 1;
        while (true) {
            if (s.x==e.x && s.y==e.y) {
                return counter;
            } else {
                d = nextStep(world, s, d);
                s = d.getMovement(s);
                counter++;
            }

        }
    }
    @StudentImplementationRequired
    @Override
    public Point[] solve(World world, Point s, Point e, DirectionVector d) {
    int counter=0;
    Point[] points= new Point[numberOfSteps(world,s,e,d)];
        while(true){
            if(s.x==e.x && s.y==e.y){
                points[counter]=s;
                return points;
            }else {
                points[counter]=s;
                d=nextStep(world,s,d);
                s=d.getMovement(s);
                counter++;
            }
        }
    }
}
