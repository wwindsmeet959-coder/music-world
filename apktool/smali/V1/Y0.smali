.class public final synthetic LV1/Y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LD2/a;LV1/S2;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, LV1/Y0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Y0;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/Y0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, LV1/Y0;->d:I

    iput-object p1, p0, LV1/Y0;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/Y0;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 14

    iget v0, p0, LV1/Y0;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v1, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v1, Le3/c;

    iget-object v2, v1, Le3/c;->a:Le3/h;

    iget-boolean v2, v2, Le3/h;->m:Z

    const/4 v3, 0x0

    const/4 v4, 0x1

    iget-object v5, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v5, Lkotlinx/serialization/descriptors/SerialDescriptor;

    if-eqz v2, :cond_0

    invoke-interface {v5}, Lkotlinx/serialization/descriptors/SerialDescriptor;->c()Lp3/d;

    move-result-object v2

    sget-object v6, Lb3/g;->k:Lb3/g;

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    invoke-static {v1, v5}, Lf3/l;->k(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {v5}, Lkotlinx/serialization/descriptors/SerialDescriptor;->e()I

    move-result v1

    move v6, v3

    :goto_1
    if-ge v6, v1, :cond_8

    invoke-interface {v5, v6}, Lkotlinx/serialization/descriptors/SerialDescriptor;->j(I)Ljava/util/List;

    move-result-object v7

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_1
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Le3/o;

    if-eqz v10, :cond_1

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v9, 0x0

    if-ne v7, v4, :cond_3

    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    goto :goto_3

    :cond_3
    move-object v7, v9

    :goto_3
    check-cast v7, Le3/o;

    const-string v8, "toLowerCase(...)"

    if-eqz v7, :cond_5

    invoke-interface {v7}, Le3/o;->names()[Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_5

    array-length v10, v7

    move v11, v3

    :goto_4
    if-ge v11, v10, :cond_5

    aget-object v12, v7, v11

    if-eqz v2, :cond_4

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v8, v12}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_4
    invoke-static {v0, v5, v12, v6}, Lf3/l;->c(Ljava/util/LinkedHashMap;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/lang/String;I)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_4

    :cond_5
    if-eqz v2, :cond_6

    invoke-interface {v5, v6}, Lkotlinx/serialization/descriptors/SerialDescriptor;->f(I)Ljava/lang/String;

    move-result-object v7

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v7, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_6
    if-eqz v9, :cond_7

    invoke-static {v0, v5, v9, v6}, Lf3/l;->c(Ljava/util/LinkedHashMap;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/lang/String;I)V

    :cond_7
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_8
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    sget-object v0, Lr2/u;->d:Lr2/u;

    :cond_9
    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileTheme;->getKey()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    invoke-interface {v1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iget-object v2, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget-object v1, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    invoke-interface {v1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->p:Z

    xor-int/lit8 v0, v0, 0x1

    iget-object v1, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v1, LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->X(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v0, LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    const/4 v0, 0x1

    iget-object v1, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v1, LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->W(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "playlists"

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    const-string v1, "root"

    invoke-interface {v0, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_5

    :cond_a
    iget-object v0, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v0, LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :goto_5
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v0, LV1/S2;

    iget-object v1, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v1, LV1/C1;

    invoke-virtual {v0, v1}, LV1/S2;->V(LV1/C1;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v0, [Z

    const/4 v1, 0x0

    aget-boolean v2, v0, v1

    if-nez v2, :cond_b

    const/4 v2, 0x1

    aput-boolean v2, v0, v1

    sget-object v0, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    invoke-virtual {v0}, Lcom/ar/music/app/playback/LaunchSound;->stop()V

    iget-object v0, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v0, LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_b
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV1/Y0;->f:Ljava/lang/Object;

    check-cast v0, LV1/R0;

    iget-object v0, v0, LV1/R0;->b:Ljava/util/List;

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    iget-object v2, p0, LV1/Y0;->e:Ljava/lang/Object;

    check-cast v2, LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->I(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
