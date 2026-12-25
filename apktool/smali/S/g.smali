.class public final LS/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/I;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LS/g;->a:I

    iput-object p1, p0, LS/g;->b:Ljava/lang/Object;

    iput-object p2, p0, LS/g;->c:Ljava/lang/Object;

    iput-object p3, p0, LS/g;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget v0, p0, LS/g;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LS/g;->b:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LS/g;->c:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v1, p0, LS/g;->d:Ljava/lang/Object;

    check-cast v1, LV1/S2;

    iget-object v1, v1, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v1, v0}, Lcom/ar/music/app/data/ProfileRepository;->discardStaged(Ljava/lang/String;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LS/g;->c:Ljava/lang/Object;

    check-cast v0, LS/i;

    iget-object v1, v0, LS/i;->a:Ljava/util/Map;

    iget-object v2, p0, LS/g;->b:Ljava/lang/Object;

    check-cast v2, LS/f;

    iget-boolean v3, v2, LS/f;->b:Z

    if-eqz v3, :cond_2

    iget-object v3, v2, LS/f;->c:LS/l;

    invoke-virtual {v3}, LS/l;->c()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    iget-object v2, v2, LS/f;->a:Ljava/lang/Object;

    if-eqz v4, :cond_1

    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    :goto_0
    iget-object v0, v0, LS/i;->b:Ljava/util/LinkedHashMap;

    iget-object v1, p0, LS/g;->d:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
