.class public final Lh1/n;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lh1/P;


# direct methods
.method public synthetic constructor <init>(Lh1/P;I)V
    .locals 0

    iput p2, p0, Lh1/n;->e:I

    iput-object p1, p0, Lh1/n;->f:Lh1/P;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lh1/n;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lh1/n;->f:Lh1/P;

    iget-object v0, v0, Lh1/P;->a:Lj1/f;

    const-string v1, "There are multiple DataStores active for the same file: "

    iget-object v2, v0, Lj1/f;->d:Lq2/n;

    invoke-virtual {v2}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu3/z;

    iget-object v2, v2, Lu3/z;->d:Lu3/k;

    invoke-virtual {v2}, Lu3/k;->p()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lj1/f;->f:LI0/E;

    monitor-enter v3

    :try_start_0
    sget-object v4, Lj1/f;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v4, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    invoke-interface {v4, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    new-instance v1, Lj1/i;

    iget-object v2, v0, Lj1/f;->a:Lu3/v;

    iget-object v3, v0, Lj1/f;->d:Lq2/n;

    invoke-virtual {v3}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu3/z;

    iget-object v4, v0, Lj1/f;->b:LD2/e;

    iget-object v5, v0, Lj1/f;->d:Lq2/n;

    invoke-virtual {v5}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu3/z;

    iget-object v6, v0, Lj1/f;->a:Lu3/v;

    invoke-interface {v4, v5, v6}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh1/Z;

    new-instance v5, Lj1/e;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v6}, Lj1/e;-><init>(Lj1/f;I)V

    invoke-direct {v1, v2, v3, v4, v5}, Lj1/i;-><init>(Lu3/v;Lu3/z;Lh1/Z;Lj1/e;)V

    return-object v1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore\'s active on the same file (by confirming that the scope is cancelled)."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    monitor-exit v3

    throw v0

    :pswitch_0
    iget-object v0, p0, Lh1/n;->f:Lh1/P;

    iget-object v0, v0, Lh1/P;->i:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/i;

    iget-object v0, v0, Lj1/i;->c:Lh1/Z;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
