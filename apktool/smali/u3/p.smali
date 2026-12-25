.class public abstract Lu3/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu3/H;


# instance fields
.field public final d:Lu3/H;


# direct methods
.method public constructor <init>(Lu3/H;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu3/p;->d:Lu3/H;

    return-void
.end method


# virtual methods
.method public O(Lu3/h;J)V
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lu3/p;->d:Lu3/H;

    invoke-interface {v0, p1, p2, p3}, Lu3/H;->O(Lu3/h;J)V

    return-void
.end method

.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Lu3/p;->d:Lu3/H;

    invoke-interface {v0}, Lu3/H;->a()Lu3/L;

    move-result-object v0

    return-object v0
.end method

.method public close()V
    .locals 1

    iget-object v0, p0, Lu3/p;->d:Lu3/H;

    invoke-interface {v0}, Lu3/H;->close()V

    return-void
.end method

.method public flush()V
    .locals 1

    iget-object v0, p0, Lu3/p;->d:Lu3/H;

    invoke-interface {v0}, Lu3/H;->flush()V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x28

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lu3/p;->d:Lu3/H;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
