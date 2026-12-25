.class public final Ls0/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/I;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ls0/I;

.field public final synthetic c:Ls0/D;

.field public final synthetic d:I

.field public final synthetic e:Ls0/I;


# direct methods
.method public synthetic constructor <init>(Ls0/I;Ls0/D;ILs0/I;I)V
    .locals 0

    iput p5, p0, Ls0/y;->a:I

    iput-object p2, p0, Ls0/y;->c:Ls0/D;

    iput p3, p0, Ls0/y;->d:I

    iput-object p4, p0, Ls0/y;->e:Ls0/I;

    iput-object p1, p0, Ls0/y;->b:Ls0/I;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final d()I
    .locals 1

    iget v0, p0, Ls0/y;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->d()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->d()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Ls0/y;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->k()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->k()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final l()Ljava/util/Map;
    .locals 1

    iget v0, p0, Ls0/y;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final m()V
    .locals 4

    iget v0, p0, Ls0/y;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/y;->c:Ls0/D;

    iget v1, p0, Ls0/y;->d:I

    iput v1, v0, Ls0/D;->g:I

    iget-object v1, p0, Ls0/y;->e:Ls0/I;

    invoke-interface {v1}, Ls0/I;->m()V

    iget v1, v0, Ls0/D;->g:I

    invoke-virtual {v0, v1}, Ls0/D;->d(I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ls0/y;->c:Ls0/D;

    iget v1, p0, Ls0/y;->d:I

    iput v1, v0, Ls0/D;->h:I

    iget-object v1, p0, Ls0/y;->e:Ls0/I;

    invoke-interface {v1}, Ls0/I;->m()V

    iget-object v1, v0, Ls0/D;->o:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ls0/A;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    const-string v0, "<this>"

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v2, v1}, Ls0/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final n()LD2/c;
    .locals 1

    iget v0, p0, Ls0/y;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->n()LD2/c;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ls0/y;->b:Ls0/I;

    invoke-interface {v0}, Ls0/I;->n()LD2/c;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
