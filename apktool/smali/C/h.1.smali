.class public final LC/h;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:LD2/a;

.field public final synthetic f:Z

.field public final synthetic g:Lc0/g;

.field public final synthetic h:Lc0/l;


# direct methods
.method public constructor <init>(LD2/a;ZLc0/g;Lc0/l;)V
    .locals 0

    iput-object p1, p0, LC/h;->e:LD2/a;

    iput-boolean p2, p0, LC/h;->f:Z

    iput-object p3, p0, LC/h;->g:Lc0/g;

    iput-object p4, p0, LC/h;->h:Lc0/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, Lu0/F;

    invoke-virtual {p1}, Lu0/F;->c()V

    iget-object v0, p0, LC/h;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, LC/h;->f:Z

    iget-object v1, p0, LC/h;->h:Lc0/l;

    iget-object v2, p0, LC/h;->g:Lc0/g;

    if-eqz v0, :cond_1

    iget-object v0, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->W()J

    move-result-wide v3

    iget-object v0, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v0}, LI0/h;->o()J

    move-result-wide v5

    invoke-virtual {v0}, LI0/h;->j()Lc0/r;

    move-result-object v7

    invoke-interface {v7}, Lc0/r;->n()V

    :try_start_0
    iget-object v7, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v7, LA/G;

    const/high16 v8, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v7, v8, v9, v3, v4}, LA/G;->x(FFJ)V

    invoke-static {p1, v2, v1}, Le0/d;->x(Lu0/F;Lc0/g;Lc0/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0, v5, v6}, Lm0/a;->j(LI0/h;J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {v0, v5, v6}, Lm0/a;->j(LI0/h;J)V

    throw p1

    :cond_1
    invoke-static {p1, v2, v1}, Le0/d;->x(Lu0/F;Lc0/g;Lc0/l;)V

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
