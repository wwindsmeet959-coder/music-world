.class public LZ1/s;
.super Ljava/util/AbstractCollection;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LZ1/q;


# direct methods
.method public synthetic constructor <init>(LZ1/q;I)V
    .locals 0

    iput p2, p0, LZ1/s;->d:I

    iput-object p1, p0, LZ1/s;->e:LZ1/q;

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 1

    iget v0, p0, LZ1/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    invoke-virtual {v0}, LZ1/q;->f()V

    return-void

    :pswitch_0
    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    invoke-virtual {v0}, LZ1/q;->f()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 2

    iget v0, p0, LZ1/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    invoke-virtual {v0, p1}, LZ1/u;->d(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    instance-of v0, p1, Ljava/util/Map$Entry;

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, LZ1/s;->e:LZ1/q;

    invoke-virtual {v1, v0, p1}, LZ1/u;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget v0, p0, LZ1/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    new-instance v1, LZ1/c;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LZ1/c;-><init>(LZ1/q;I)V

    return-object v1

    :pswitch_0
    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    new-instance v1, LZ1/c;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LZ1/c;-><init>(LZ1/q;I)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 2

    iget v0, p0, LZ1/s;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    instance-of v0, p1, Ljava/util/Map$Entry;

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, LZ1/s;->e:LZ1/q;

    invoke-virtual {v1, v0, p1}, LZ1/u;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LZ1/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    iget v0, v0, LZ1/q;->i:I

    return v0

    :pswitch_0
    iget-object v0, p0, LZ1/s;->e:LZ1/q;

    iget v0, v0, LZ1/q;->i:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
