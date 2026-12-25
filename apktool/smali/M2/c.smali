.class public final LM2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/j;
.implements LM2/d;


# instance fields
.field public final a:LM2/j;

.field public final b:I


# direct methods
.method public constructor <init>(LM2/j;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM2/c;->a:LM2/j;

    iput p2, p0, LM2/c;->b:I

    if-ltz p2, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "count must be non-negative, but was "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p2, 0x2e

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final a(I)LM2/j;
    .locals 2

    iget v0, p0, LM2/c;->b:I

    add-int/2addr v0, p1

    if-gez v0, :cond_0

    new-instance v0, LM2/c;

    invoke-direct {v0, p0, p1}, LM2/c;-><init>(LM2/j;I)V

    goto :goto_0

    :cond_0
    new-instance p1, LM2/c;

    iget-object v1, p0, LM2/c;->a:LM2/j;

    invoke-direct {p1, v1, v0}, LM2/c;-><init>(LM2/j;I)V

    move-object v0, p1

    :goto_0
    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LM2/b;

    invoke-direct {v0, p0}, LM2/b;-><init>(LM2/c;)V

    return-object v0
.end method
