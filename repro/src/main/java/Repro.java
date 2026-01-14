import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Source;

import java.io.File;
import java.io.IOException;

public class Repro {
    public static void main(String[] args) throws IOException {
        try (Context ctx = Context.newBuilder()
                .allowAllAccess(true)
                .arguments("ruby", args)
                .build()) {
            Source source = Source.newBuilder("ruby", new File("../plugins/package-managers/bundler/src/main/resources/resolve_dependencies.rb")).build();
            ctx.eval(source);
            System.out.println("OK");
        }
    }
}
