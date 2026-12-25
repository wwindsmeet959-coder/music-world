.class public abstract Lw2/g;
.super Lw2/a;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lu2/d;)V
    .locals 1

    invoke-direct {p0, p1}, Lw2/a;-><init>(Lu2/d;)V

    if-eqz p1, :cond_1

    invoke-interface {p1}, Lu2/d;->getContext()Lu2/i;

    move-result-object p1

    sget-object v0, Lu2/j;->d:Lu2/j;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Coroutines with restricted suspension must have EmptyCoroutineContext"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final getContext()Lu2/i;
    .locals 1

    sget-object v0, Lu2/j;->d:Lu2/j;

    return-object v0
.end method
