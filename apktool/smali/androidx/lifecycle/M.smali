.class public final Landroidx/lifecycle/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/V;


# virtual methods
.method public final c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "extras"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, Landroidx/lifecycle/P;

    invoke-direct {p1}, Landroidx/lifecycle/P;-><init>()V

    return-object p1
.end method
