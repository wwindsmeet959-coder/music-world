.class public abstract Lw2/i;
.super Lw2/c;
.source "SourceFile"

# interfaces
.implements LE2/i;


# instance fields
.field private final arity:I


# direct methods
.method public constructor <init>(ILu2/d;)V
    .locals 0

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    iput p1, p0, Lw2/i;->arity:I

    return-void
.end method


# virtual methods
.method public getArity()I
    .locals 1

    iget v0, p0, Lw2/i;->arity:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Lw2/a;->getCompletion()Lu2/d;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LE2/x;->a:LE2/y;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LE2/y;->a(LE2/i;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "renderLambdaToString(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-super {p0}, Lw2/a;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method
