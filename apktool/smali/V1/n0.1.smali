.class public final synthetic LV1/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:Z

.field public final synthetic h:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(ZLV1/S2;Lcom/ar/music/app/data/Track;ZLjava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/n0;->d:Z

    iput-object p2, p0, LV1/n0;->e:LV1/S2;

    iput-object p3, p0, LV1/n0;->f:Lcom/ar/music/app/data/Track;

    iput-boolean p4, p0, LV1/n0;->g:Z

    iput-object p5, p0, LV1/n0;->h:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, LV1/n0;->d:Z

    iget-object v1, p0, LV1/n0;->e:LV1/S2;

    iget-object v2, p0, LV1/n0;->f:Lcom/ar/music/app/data/Track;

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, LV1/n0;->g:Z

    if-eqz v0, :cond_1

    invoke-virtual {v1}, LV1/S2;->f0()V

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LV1/n0;->h:Ljava/util/List;

    invoke-virtual {v1, v0, v2}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :goto_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
