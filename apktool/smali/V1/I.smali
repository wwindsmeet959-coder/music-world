.class public final LV1/I;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Palette;)V
    .locals 2

    const-string v0, "palette"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getInk()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->a:J

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getBase()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->b:J

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getDeep()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->c:J

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->d:J

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getGlow()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->e:J

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getPaper()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, LV1/I;->f:J

    return-void
.end method
