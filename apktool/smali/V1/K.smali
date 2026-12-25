.class public final synthetic LV1/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/ar/music/app/data/Palette;

.field public final synthetic f:LV/q;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:F

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/K;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/K;->e:Lcom/ar/music/app/data/Palette;

    iput-object p3, p0, LV1/K;->f:LV/q;

    iput-object p4, p0, LV1/K;->g:Ljava/lang/String;

    iput p5, p0, LV1/K;->h:F

    iput-object p6, p0, LV1/K;->i:Ljava/lang/String;

    iput p7, p0, LV1/K;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/K;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget v4, p0, LV1/K;->h:F

    iget-object v5, p0, LV1/K;->i:Ljava/lang/String;

    iget-object v0, p0, LV1/K;->d:Ljava/lang/String;

    iget-object v1, p0, LV1/K;->e:Lcom/ar/music/app/data/Palette;

    iget-object v2, p0, LV1/K;->f:LV/q;

    iget-object v3, p0, LV1/K;->g:Ljava/lang/String;

    invoke-static/range {v0 .. v7}, Lm0/d;->a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
