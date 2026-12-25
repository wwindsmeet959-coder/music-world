.class public interface abstract Lo/p0;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Z
.end method

.method public abstract e(JLo/r;Lo/r;Lo/r;)Lo/r;
.end method

.method public abstract f(JLo/r;Lo/r;Lo/r;)Lo/r;
.end method

.method public abstract g(Lo/r;Lo/r;Lo/r;)J
.end method

.method public h(Lo/r;Lo/r;Lo/r;)Lo/r;
    .locals 6

    invoke-interface {p0, p1, p2, p3}, Lo/p0;->g(Lo/r;Lo/r;Lo/r;)J

    move-result-wide v1

    move-object v0, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-interface/range {v0 .. v5}, Lo/p0;->e(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method
