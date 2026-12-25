.class public final synthetic LV1/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Li0/f;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LD2/a;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;ZLjava/lang/String;LD2/a;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/v;->d:Li0/f;

    iput-object p2, p0, LV1/v;->e:Ljava/lang/String;

    iput-boolean p3, p0, LV1/v;->f:Z

    iput-object p4, p0, LV1/v;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/v;->h:LD2/a;

    iput p6, p0, LV1/v;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/v;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v0, p0, LV1/v;->d:Li0/f;

    iget-object v1, p0, LV1/v;->e:Ljava/lang/String;

    iget-object v3, p0, LV1/v;->g:Ljava/lang/String;

    iget-object v4, p0, LV1/v;->h:LD2/a;

    iget-boolean v2, p0, LV1/v;->f:Z

    invoke-static/range {v0 .. v6}, Landroid/support/v4/media/session/b;->n(Li0/f;Ljava/lang/String;ZLjava/lang/String;LD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
