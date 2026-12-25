.class public abstract Lu2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/g;


# instance fields
.field public final d:Lu2/h;


# direct methods
.method public constructor <init>(Lu2/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu2/a;->d:Lu2/h;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public f(Lu2/h;)Lu2/g;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()Lu2/h;
    .locals 1

    iget-object v0, p0, Lu2/a;->d:Lu2/h;

    return-object v0
.end method

.method public k(Lu2/h;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->k(Lu2/g;Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1
.end method
