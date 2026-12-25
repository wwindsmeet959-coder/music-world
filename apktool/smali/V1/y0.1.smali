.class public final synthetic LV1/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:F

.field public final synthetic f:LD2/c;

.field public final synthetic g:LK2/a;

.field public final synthetic h:LJ/c0;


# direct methods
.method public synthetic constructor <init>(ZFLD2/c;LK2/a;LJ/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/y0;->d:Z

    iput p2, p0, LV1/y0;->e:F

    iput-object p3, p0, LV1/y0;->f:LD2/c;

    iput-object p4, p0, LV1/y0;->g:LK2/a;

    iput-object p5, p0, LV1/y0;->h:LJ/c0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v7

    iget-object v5, p0, LV1/y0;->g:LK2/a;

    iget-object v6, p0, LV1/y0;->h:LJ/c0;

    iget-boolean v2, p0, LV1/y0;->d:Z

    iget v3, p0, LV1/y0;->e:F

    iget-object v4, p0, LV1/y0;->f:LD2/c;

    invoke-static/range {v2 .. v7}, LV1/C0;->v(ZFLD2/c;LK2/a;LJ/c0;F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
