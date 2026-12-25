.class public final synthetic LV1/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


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

    iput-boolean p1, p0, LV1/A0;->d:Z

    iput p2, p0, LV1/A0;->e:F

    iput-object p3, p0, LV1/A0;->f:LD2/c;

    iput-object p4, p0, LV1/A0;->g:LK2/a;

    iput-object p5, p0, LV1/A0;->h:LJ/c0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lo0/s;

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lo0/s;->a()V

    iget-wide p1, p1, Lo0/s;->c:J

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v5

    iget-object v3, p0, LV1/A0;->g:LK2/a;

    iget-object v4, p0, LV1/A0;->h:LJ/c0;

    iget-boolean v0, p0, LV1/A0;->d:Z

    iget v1, p0, LV1/A0;->e:F

    iget-object v2, p0, LV1/A0;->f:LD2/c;

    invoke-static/range {v0 .. v5}, LV1/C0;->v(ZFLD2/c;LK2/a;LJ/c0;F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
