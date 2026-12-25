.class public final synthetic LV1/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, LV1/Z;->d:I

    iput-boolean p1, p0, LV1/Z;->e:Z

    iput-object p2, p0, LV1/Z;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/Z;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/Z;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LV1/Z;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/Z;->g:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    iget-boolean v1, p0, LV1/Z;->e:Z

    iget-object v2, p0, LV1/Z;->f:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    invoke-static {v1, v2}, Lr2/A;->o(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    const/4 v3, 0x6

    iget-object v4, p0, LV1/Z;->h:Ljava/lang/Object;

    check-cast v4, LJ/c0;

    if-lt v1, v3, :cond_1

    const-string v1, "Choose up to 6 favourite genres."

    invoke-interface {v4, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    invoke-interface {v4, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    const-string v3, "<this>"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v3, Ljava/util/LinkedHashSet;

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v4

    add-int/lit8 v4, v4, 0x1

    invoke-static {v4}, Lr2/x;->n(I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/LinkedHashSet;-><init>(I)V

    check-cast v1, Ljava/util/Collection;

    invoke-virtual {v3, v1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v3, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    move-object v1, v3

    :goto_0
    invoke-interface {v0, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-boolean v0, p0, LV1/Z;->e:Z

    iget-object v1, p0, LV1/Z;->f:Ljava/lang/Object;

    check-cast v1, LV1/S2;

    iget-object v2, p0, LV1/Z;->g:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/Track;

    if-eqz v0, :cond_2

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LV1/Z;->h:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v1, v0, v2}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    :goto_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
