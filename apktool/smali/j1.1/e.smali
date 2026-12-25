.class public final Lj1/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lj1/f;


# direct methods
.method public synthetic constructor <init>(Lj1/f;I)V
    .locals 0

    iput p2, p0, Lj1/e;->e:I

    iput-object p1, p0, Lj1/e;->f:Lj1/f;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lj1/e;->e:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lj1/f;->f:LI0/E;

    iget-object v1, p0, Lj1/e;->f:Lj1/f;

    monitor-enter v0

    :try_start_0
    sget-object v2, Lj1/f;->e:Ljava/util/LinkedHashSet;

    iget-object v1, v1, Lj1/f;->d:Lq2/n;

    invoke-virtual {v1}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu3/z;

    iget-object v1, v1, Lu3/z;->d:Lu3/k;

    invoke-virtual {v1}, Lu3/k;->p()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :pswitch_0
    iget-object v0, p0, Lj1/e;->f:Lj1/f;

    iget-object v1, v0, Lj1/f;->c:LA/z;

    invoke-virtual {v1}, LA/z;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu3/z;

    invoke-static {v1}, Lv3/c;->a(Lu3/z;)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_0

    iget-object v0, v1, Lu3/z;->d:Lu3/k;

    invoke-virtual {v0}, Lu3/k;->p()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lu1/c;->h(Ljava/lang/String;Z)Lu3/z;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OkioStorage requires absolute paths, but did not get an absolute path from producePath = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lj1/f;->c:LA/z;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", instead got "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
