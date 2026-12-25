.class public final synthetic LV1/Y2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:LV1/S2;

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Y2;->d:LV1/S2;

    iput-object p2, p0, LV1/Y2;->e:Lcom/ar/music/app/data/Track;

    iput p3, p0, LV1/Y2;->f:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LV1/Y2;->e:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget v1, p0, LV1/Y2;->f:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x4

    iget-object v3, p0, LV1/Y2;->d:LV1/S2;

    invoke-static {v3, v0, v1, v2}, LV1/S2;->F(LV1/S2;Ljava/lang/String;Ljava/lang/Integer;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
