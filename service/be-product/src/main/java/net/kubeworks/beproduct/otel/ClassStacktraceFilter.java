package net.kubeworks.beproduct.otel;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.sdk.trace.ReadableSpan;
import java.util.logging.Level;
import java.util.logging.Logger;

import java.util.function.Predicate;

public class ClassStacktraceFilter implements Predicate<ReadableSpan> {

    private static final AttributeKey<String> NS = AttributeKey.stringKey("code.namespace");
    private static final AttributeKey<String> FN = AttributeKey.stringKey("code.function.name");
    private static final Logger log = Logger.getLogger(ClassStacktraceFilter.class.getName());
    private static final String PREFIX = "net.kubeworks.";

    @Override
    public boolean test(ReadableSpan span) {
        String ns = span.getAttribute(NS);
        if (ns == null) {
            String fn = span.getAttribute(FN); // 신규 semconv: FQN.method
            ns = fn;
        }
        boolean matched = ns != null && ns.startsWith(PREFIX);
        if (log.isLoggable(Level.FINE)) {
            log.fine("stacktrace filter: name=" + span.getName() + ", ns=" + ns + ", matched=" + matched);
        }
        return ns != null && ns.startsWith("net.kubeworks.");
    }
}
