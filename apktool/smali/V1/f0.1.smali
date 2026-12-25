.class public final synthetic LV1/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LV/q;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LV/q;ZZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/f0;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/f0;->e:LV/q;

    iput-boolean p3, p0, LV1/f0;->f:Z

    iput-boolean p4, p0, LV1/f0;->g:Z

    iput p5, p0, LV1/f0;->h:I

    iput p6, p0, LV1/f0;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/f0;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-boolean v3, p0, LV1/f0;->g:Z

    iget v6, p0, LV1/f0;->i:I

    iget-object v0, p0, LV1/f0;->d:Ljava/lang/String;

    iget-object v1, p0, LV1/f0;->e:LV/q;

    iget-boolean v2, p0, LV1/f0;->f:Z

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
