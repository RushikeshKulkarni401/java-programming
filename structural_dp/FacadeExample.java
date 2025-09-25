class AudioSystem {
    public void on() {
        System.out.println("Audio System is ON");
    }

    public void setVolume(int level) {
        System.out.println("Audio System volume set to " + level);
    }
}

class VideoSystem {
    public void on() {
        System.out.println("Video System is ON");
    }

    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }
}

class PopcornPopper {
    public void on() {
        System.out.println("Popcorn Popper is ON");
    }

    public void pop() {
        System.out.println("Popping popcorn!");
    }
}

class HomeTheaterFacade {
    private AudioSystem autio;
    private VideoSystem video;
    private PopcornPopper popcornPopper;

    public HomeTheaterFacade(AudioSystem audio, VideoSystem video, PopcornPopper popcornPopper) {
        this.autio = audio;
        this.video = video;
        this.popcornPopper = popcornPopper;
    }

    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        popcornPopper.on();
        popcornPopper.pop();
        autio.on();
        autio.setVolume(5);
        video.on();
        video.play(movie);
    }
}


public class FacadeExample {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(new AudioSystem(), new VideoSystem(), new PopcornPopper());
        homeTheater.watchMovie("Inception");
    }
}