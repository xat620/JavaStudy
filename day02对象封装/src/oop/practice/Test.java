package oop.practice;

public class Test {

    static void main(String[] args) {
        Movie[] movies = new Movie[5];
        movies[0] = new Movie(1, "a good time", 9.8, "10000",
                "xiao",
                new String[]{"xiao", "kong", "bao"},
                "qingchun");
        movies[1] = new Movie(1, "a good time", 9.8, "10000",
                "xiao",
                new String[]{"xiao", "kong", "bao"},
                "qingchun");
        movies[2] = new Movie(1, "a good time", 9.8, "10000",
                "xiao",
                new String[]{"xiao", "kong", "bao"},
                "qingchun");
        movies[3] = new Movie(1, "a good time", 9.8, "10000",
                "xiao",
                new String[]{"xiao", "kong", "bao"},
                "qingchun");
        movies[4] = new Movie(1, "a good time", 9.8, "10000",
                "xiao",
                new String[]{"xiao", "kong", "bao"},
                "qingchun");
        showAllMovies(movies);
        findMovieById(movies, 1);
    }

    public static void showAllMovies(Movie[] movies) {
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            System.out.println("电影名称是：" + movie.getName());
            System.out.println("电影评分是：" + movie.getRate());
            System.out.println("电影主演是：");
            String[] actors=movie.getActors();
            for(int j=0;j<actors.length;j++){
                System.out.print(actors[j]+" ");
            }
            System.out.println();
        }
    }

    public static void findMovieById(Movie[] movies,int id){

        for(int i=0;i< movies.length;i++){
            Movie movie=movies[i];
            if(movie.getId()==id){
                System.out.println("电影名称是：" + movie.getName());
                System.out.println("电影评分是：" + movie.getRate());
                System.out.println("电影主演是：");
                String[] actors=movie.getActors();
                for(int j=0;j<actors.length;j++){
                    System.out.print(actors[j]+" ");
                }
                System.out.println();
            }
        }
    }
}
