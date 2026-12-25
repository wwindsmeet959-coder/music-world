.class public final Lc/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lc/z;


# direct methods
.method public synthetic constructor <init>(Lc/z;I)V
    .locals 0

    iput p2, p0, Lc/s;->e:I

    iput-object p1, p0, Lc/s;->f:Lc/z;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lc/s;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lc/b;

    const-string v0, "backEvent"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lc/s;->f:Lc/z;

    iget-object v0, p1, Lc/z;->c:Ld/e;

    if-nez v0, :cond_2

    iget-object p1, p1, Lc/z;->b:Lr2/j;

    invoke-virtual {p1}, Lr2/j;->a()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ld/e;

    iget-boolean v1, v1, Ld/e;->a:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    check-cast v0, Ld/e;

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lc/b;

    const-string v0, "backEvent"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lc/s;->f:Lc/z;

    iget-object v0, p1, Lc/z;->b:Lr2/j;

    invoke-virtual {v0}, Lr2/j;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ld/e;

    iget-boolean v2, v2, Ld/e;->a:Z

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    :goto_1
    check-cast v1, Ld/e;

    iget-object v0, p1, Lc/z;->c:Ld/e;

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Lc/z;->a()V

    :cond_5
    iput-object v1, p1, Lc/z;->c:Ld/e;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
